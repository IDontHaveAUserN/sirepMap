package com.example.sirep.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.Room;

import com.example.sirep.Adapter.AdapterDistribuicaoVotos;
import com.example.sirep.Data.AppDatabase;
import com.example.sirep.Map.CEN24MesaMapping;
import com.example.sirep.Map.MesaMap;
import com.example.sirep.Modal.ConfirmarAtaModal;
import com.example.sirep.Modal.ConfirmarFechamentoModal;
import com.example.sirep.Modal.UssdStyleModal;
import com.example.sirep.Model.ModelDistribuicaoVotos;
import com.example.sirep.R;
import com.example.sirep.Repo.AtaRepo;
import com.example.sirep.Request.AtaRequest;
import com.example.sirep.Response.AtaAPIResponse;
import com.example.sirep.Service.RetrofitClient;
import com.example.sirep.databinding.ActivityAtaBinding;

import java.util.ArrayList;

public class AtaActivity extends AppCompatActivity implements ConfirmarAtaModal.ConfirmarAtaListiner, ConfirmarFechamentoModal.ConfirmarFechamentoListener {

    private ActivityAtaBinding binding;
    private AdapterDistribuicaoVotos adapter;
    private ArrayList<ModelDistribuicaoVotos> modelList;
    private AtaRepo ataRepo;
    private AppDatabase db;
    String smsDistribuicao;
    String tipoCandidatoNome;
    private AtaRequest ultimaAtaRequest;
    private UssdStyleModal loadingModal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityAtaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar Database e Repositório
        setupDatabase();
        setupBackPressedCallback();

        String tipoEleicao = getIntent().getStringExtra("tipo_eleicao");
        String tipoCandidate = getIntent().getStringExtra("tipo_candidato");
        String circulo = getIntent().getStringExtra("circulo");
        String setor = getIntent().getStringExtra("setor");
        String distrito = getIntent().getStringExtra("distrito");
        String tabanca = getIntent().getStringExtra("tabanca");
        String mesa = getIntent().getStringExtra("mesa");
        String inscritosMesa = getIntent().getStringExtra("inscritos");

        preencherDadosCabecalho(tipoEleicao, tipoCandidate, circulo, setor, distrito, tabanca, mesa, inscritosMesa);
        initRecyclerView(tipoEleicao, tipoCandidate);

        binding.btnSalvarAta.setOnClickListener(v -> {
            salvarAta();
        });
    }

    private void setupDatabase() {
        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "sirep-database")
                .fallbackToDestructiveMigration() // Isso vai recriar o banco com o novo schema
                .allowMainThreadQueries()
                .build();

        // Usar o RetrofitClient existente
        ataRepo = new AtaRepo(RetrofitClient.postAtaApiService(), db.ataDao());
    }

    private void setupBackPressedCallback() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                mostrarConfirmacaoFechamentoModal();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void preencherDadosCabecalho(String tipoEleicao, String tipoCandidato, String circulo, String setor, String distrito, String tabanca, String mesa, String inscritos) {
        binding.textTipoEleicao.setText("Eleição "+ (tipoEleicao != null ? tipoEleicao : "Eleição Legislativa"));
        binding.nameavatar.setText(tipoCandidato);
        binding.textCirculo.setText(circulo);
        binding.textSetor.setText("Setor - "+setor);
        binding.textDistrito.setText("Distrito "+distrito);
        binding.textTabanca.setText(tabanca);
        binding.textMesa.setText(mesa != null ? mesa : "MesaModel 001");
        if (inscritos != null && !inscritos.isEmpty() && !inscritos.equals("0")) {
            binding.textTotalEleitores.setText("Total de eleitores: " + inscritos);
        } else {
            binding.textTotalEleitores.setText("Total de eleitores: 200");
        }
        binding.textVotosValidos.setText("Votos válidos: 0");
    }

    private void initRecyclerView(String tipoEleicao, String tipoCandidato) {
        modelList = new ArrayList<>();
        binding.recyclerViewDistribuicaoVotos.setHasFixedSize(true);
        LinearLayoutManager verticalLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        binding.recyclerViewDistribuicaoVotos.setLayoutManager(verticalLayout);

        if (tipoEleicao != null && tipoEleicao.trim().contains("Legislativa")) {
            getPartidosLegislativa(modelList);
            smsDistribuicao = "Distribuição dos votos por partido";
            tipoCandidatoNome = "Partido";
        } else {
            getCandidato(modelList);
            smsDistribuicao = "Distribuição dos votos por candidato";
            tipoCandidatoNome = "Candidato";
        }

        adapter = new AdapterDistribuicaoVotos(this, modelList);
        binding.recyclerViewDistribuicaoVotos.setAdapter(adapter);
        binding.titleDistribuicao.setText(smsDistribuicao);
        binding.nameavatar.setText(tipoCandidatoNome);
    }

    private void getPartidosLegislativa(ArrayList<ModelDistribuicaoVotos> model) {
        model.clear();
        model.add(new ModelDistribuicaoVotos(1, R.drawable.avatar1, "PUSD"));
        model.add(new ModelDistribuicaoVotos(2, R.drawable.avatar2, "FREPASNA"));
        model.add(new ModelDistribuicaoVotos(3, R.drawable.avatar3, "MUNDO-GB"));
        model.add(new ModelDistribuicaoVotos(4, R.drawable.avatar4, "PS"));
        model.add(new ModelDistribuicaoVotos(5, R.drawable.avatar5, "PSTGB"));
        model.add(new ModelDistribuicaoVotos(6, R.drawable.avatar6, "PLS"));
        model.add(new ModelDistribuicaoVotos(7, R.drawable.avatar7, "PALDG"));
        model.add(new ModelDistribuicaoVotos(8, R.drawable.avatar8, "FLING"));
        model.add(new ModelDistribuicaoVotos(9, R.drawable.avatar9, "PRNKG"));
        model.add(new ModelDistribuicaoVotos(10, R.drawable.avatar10, "PLC"));
        model.add(new ModelDistribuicaoVotos(11, R.drawable.avatar11, "MSD"));
        model.add(new ModelDistribuicaoVotos(12, R.drawable.avatar12, "PT"));
        model.add(new ModelDistribuicaoVotos(13, R.drawable.avatar13, "PDP"));
        model.add(new ModelDistribuicaoVotos(14, R.drawable.avatar14, "OCDER"));
    }

    private void getCandidato(ArrayList<ModelDistribuicaoVotos> model) {
        model.clear();
        model.add(new ModelDistribuicaoVotos(1, R.drawable.avatar1, "José Mário Vaz"));
        model.add(new ModelDistribuicaoVotos(2, R.drawable.avatar2, "Mamadu Iaia"));
        model.add(new ModelDistribuicaoVotos(3, R.drawable.avatar3, "Fernando Bequisa"));
        model.add(new ModelDistribuicaoVotos(4, R.drawable.avatar4, "Fernando Dias Costa"));
        model.add(new ModelDistribuicaoVotos(5, R.drawable.avatar5, "João de Deus Mendes"));
        model.add(new ModelDistribuicaoVotos(6, R.drawable.avatar6, "Honorio A. Lopes"));
        model.add(new ModelDistribuicaoVotos(7, R.drawable.avatar7, "João Bernardo Vaz"));
        model.add(new ModelDistribuicaoVotos(8, R.drawable.avatar8, "Gabriel Indi"));
        model.add(new ModelDistribuicaoVotos(9, R.drawable.avatar9, "Mário da Silva Júnior"));
        model.add(new ModelDistribuicaoVotos(10, R.drawable.avatar10, "Baciro Dja"));
        model.add(new ModelDistribuicaoVotos(11, R.drawable.avatar11, "Umaro Sissoco Emablo"));
        model.add(new ModelDistribuicaoVotos(12, R.drawable.avatar12, "Siga Batista"));
    }

    private int getIntFromEditText(EditText editText) {
        try {
            String text = editText.getText().toString().trim();
            if (text.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private boolean validarDadosAntesDeSalvar(int votantes, int validos, int nulos, int brancos, int protestos, int abstencoes) {
        if (votantes <= 0) {
            Toast.makeText(this, "Número de votantes deve ser maior que zero", Toast.LENGTH_SHORT).show();
            return false;
        }

        int totalVotos = validos + nulos + brancos;
//        if (totalVotos != votantes) {
//            Toast.makeText(this,
//                    "A soma dos votos (" + totalVotos + ") deve ser igual aos votantes (" + votantes + ")",
//                    Toast.LENGTH_LONG).show();
//            return false;
//        }
        return true;
    }

    private void salvarAta(){
        int votantes = getIntFromEditText(binding.editVotante);
        int validos = getIntFromEditText(binding.editValido);
        int nulos = getIntFromEditText(binding.editNulo);
        int brancos = getIntFromEditText(binding.editBranco);
        int protestos = getIntFromEditText(binding.editProtesto);
        int abstencoes = getIntFromEditText(binding.editAbstencao);

        if (!validarDadosAntesDeSalvar(votantes, validos, nulos, brancos, protestos, abstencoes)) {
            return;
        }

        String tabancaNome = getIntent().getStringExtra("tabanca");
        String mesaTexto = getIntent().getStringExtra("mesa");

        MesaMap mesaMap = new MesaMap();
        int inscritos = mesaMap.getInscritosForMesa(tabancaNome, mesaTexto);

        int mesaId = getMesaIdFromMapping(tabancaNome, mesaTexto);

        Log.d("AtaActivity", "Mesa ID found: " + mesaId);

        if (mesaId == -1) {
            Toast.makeText(this, "Erro: Mesa não encontrada no mapeamento", Toast.LENGTH_LONG).show();
            return;
        }

        // Determine election type
        String tipoEleicao = getIntent().getStringExtra("tipo_eleicao");
        String ataTipo = (tipoEleicao != null && tipoEleicao.contains("Legislativa")) ? "L" : "P";

        ultimaAtaRequest = new AtaRequest(
                mesaId,
                ataTipo,
                validos,
                nulos,
                brancos,
                protestos,
                abstencoes,
                votantes,
                "2"
        );

        mostrarModalConfirmacaoSalvarAta();
    }

    private int getMesaIdFromMapping(String tabancaNome, String mesaTexto) {
        String circulo = getIntent().getStringExtra("circulo");

        Log.d("AtaActivity", "getMesaIdFromMapping called:");
        Log.d("AtaActivity", "Tabanca: '" + tabancaNome + "'");
        Log.d("AtaActivity", "Mesa: '" + mesaTexto + "'");
        Log.d("AtaActivity", "Circulo: '" + circulo + "'");

        if ("C. E. Nº 24".equals(circulo) || "Circulo 24".equals(circulo)) {
            int mesaId = CEN24MesaMapping.getMesaId(tabancaNome, mesaTexto);
            Log.d("AtaActivity", "CEN24MesaMapping returned: " + mesaId);

            String mesaNumero = mesaTexto.replace("Mesa ", "").trim();
            String key = tabancaNome + "_" + mesaNumero;
            Log.d("AtaActivity", "Looking for key: '" + key + "'");

            // Debug: Check if the key exists in the mapping
            boolean keyExists = CEN24MesaMapping.isValidMesa(tabancaNome, mesaTexto);
            Log.d("AtaActivity", "Key exists in mapping: " + keyExists);

            return mesaId;
        }
        return -1; // Not found
    }

    private void salvarAtaNoServidor(AtaRequest request) {
        mostrarModalLoading();

        ataRepo.salvarAtaNoServidor(request, new AtaRepo.AtaCallback() {
            @Override
            public void onSuccess(AtaAPIResponse response) {
                runOnUiThread(() -> {
                    if (response != null && "success".equals(response.estatuto)) {
                        mostrarResultadoFinal("Ata registada com sucesso", true);
                    } else {
                        String erro = response != null ? response.mensagem : "Resposta inválida do servidor";
                        mostrarResultadoFinal(erro, false);
                    }
                });
            }

            @Override
            public void onError(String errorMessage) {
                runOnUiThread(() -> {
                    mostrarResultadoFinal("Erro de conexão: " + errorMessage, false);
                });
            }
        });
    }

    private void mostrarModalLoading() {
        runOnUiThread(() -> {
            // Usar o novo método factory com arguments
            loadingModal = UssdStyleModal.newInstance("Por favor, aguarde...", true);
            loadingModal.show(getSupportFragmentManager(), "LoadingModal");
        });
    }

    private void mostrarResultadoFinal(String mensagem, boolean sucesso) {
        runOnUiThread(() -> {
            if (loadingModal != null && loadingModal.isVisible()) {
                // Mudar o texto para a mensagem final e parar o círculo
                loadingModal.mostrarResultado(mensagem, sucesso);

                // Fechar o modal após delay apenas em caso de sucesso
                if (sucesso) {
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (loadingModal != null && loadingModal.isVisible()) {
                            loadingModal.dismissAllowingStateLoss();
                            navegarParaProximaTela();
                        }
                    }, 2500);
                } else {
                    // Em caso de erro, manter o modal aberto por mais tempo
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (loadingModal != null && loadingModal.isVisible()) {
                            loadingModal.dismissAllowingStateLoss();
                        }
                    }, 3000);
                }
            }
        });
    }

    private void mostrarModalConfirmacaoSalvarAta() {
        ConfirmarAtaModal modal = ConfirmarAtaModal.newInstance();
        modal.setListener(this);
        modal.show(getSupportFragmentManager(), "ConfirmarAtaModal");
    }

    private void mostrarConfirmacaoFechamentoModal() {
        ConfirmarFechamentoModal modal = ConfirmarFechamentoModal.newInstance(
                "Confirmação de saída",
                "Pretendes sair do registo da ata de votação? Nenhuma informação será registada caso não concluas o processo");
        modal.setListener(this);
        modal.show(getSupportFragmentManager(), "ConfirmarFechamentoModal");
    }

    @Override
    public void onCancelar() {
        ConfirmarAtaModal modal = (ConfirmarAtaModal) getSupportFragmentManager().findFragmentByTag("ConfirmarAtaModal");
        if (modal != null && modal.isVisible()) {
            modal.dismissAllowingStateLoss();
        }
    }

    @Override
    public void onConfirmar() {
        ConfirmarAtaModal modal = (ConfirmarAtaModal) getSupportFragmentManager().findFragmentByTag("ConfirmarAtaModal");
        if (modal != null && modal.isVisible()) {
            modal.dismissAllowingStateLoss();
        }

        if (ultimaAtaRequest != null) {
            salvarAtaNoServidor(ultimaAtaRequest);
        }
    }

    private void navegarParaProximaTela() {
        Intent intent = new Intent(this, EnviarAtaActivity.class);

        intent.putExtra("tipo_eleicao", getIntent().getStringExtra("tipo_eleicao"));
        intent.putExtra("regiao", getIntent().getStringExtra("regiao"));
        intent.putExtra("circulo", getIntent().getStringExtra("circulo"));
        intent.putExtra("setor", getIntent().getStringExtra("setor"));
        intent.putExtra("distrito", getIntent().getStringExtra("distrito"));
        intent.putExtra("tabanca", getIntent().getStringExtra("tabanca"));
        intent.putExtra("mesa", getIntent().getStringExtra("mesa"));
        intent.putExtra("inscritos", getIntent().getStringExtra("inscritos"));

        startActivity(intent);
        finish();
    }

    @Override
    public void onCancelarFechamento() {
        ConfirmarFechamentoModal modal = (ConfirmarFechamentoModal) getSupportFragmentManager().findFragmentByTag("ConfirmarFechamentoModal");
        if (modal != null && modal.isVisible()) {
            modal.dismissAllowingStateLoss();
        }
    }

    @Override
    public void onConfirmarFechamento() {
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null) {
            db.close();
        }
        binding = null;
    }
}