package com.example.sirep.Modal;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.sirep.Activities.AtaActivity;
import com.example.sirep.Adapter.CustomDropdownAdapter;
import com.example.sirep.Map.CirculoMap;
import com.example.sirep.Map.DistritoMap;
import com.example.sirep.Map.MesaMap;
import com.example.sirep.Map.RegiaoMap;
import com.example.sirep.Map.SetorMap;
import com.example.sirep.Map.TabancaMap;
import com.example.sirep.R;
import com.example.sirep.databinding.ModalTipoEleicaoBinding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EleicaoModal extends DialogFragment {
    private ModalTipoEleicaoBinding binding;
    private static final String ARG_TITLE = "arg_title";
    private static final String TAG = "EleicaoModal";

    private RegiaoMap regiaoMap;
    private CirculoMap circuloMap;
    private SetorMap setorMap;
    private DistritoMap distritoMap;
    private TabancaMap tabancaMap;
    private MesaMap mesaMap;

    public static EleicaoModal newInstance(String title) {
        EleicaoModal modal = new EleicaoModal();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        modal.setArguments(args);
        return modal;
    }

    @Override
    public void onStart() {
        super.onStart();
        setupWindow();
    }

    private void setupWindow() {
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT);

            int screenWidth = getResources().getDisplayMetrics().widthPixels;
            int desireWidth = (int) (450 * getResources().getDisplayMetrics().density);

            if (screenWidth < desireWidth) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                window.setGravity(Gravity.CENTER);
            } else {
                window.setLayout(desireWidth, ViewGroup.LayoutParams.MATCH_PARENT);
                window.setGravity(Gravity.END);
            }
            window.setBackgroundDrawable(new ColorDrawable(Color.WHITE));
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(STYLE_NORMAL, R.style.CustomBottomSheetDialogTheme);
        setCancelable(false);

        // Initialize all map classes
        regiaoMap = new RegiaoMap();
        circuloMap = new CirculoMap();
        setorMap = new SetorMap();
        distritoMap = new DistritoMap();
        tabancaMap = new TabancaMap();
        mesaMap = new MesaMap();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ModalTipoEleicaoBinding.inflate(inflater, container, false);
        setupUI();
        return binding.getRoot();
    }

    private void setupUI() {
        binding.btnFechar.setOnClickListener(v -> dismiss());

        if (getArguments() != null) {
            String title = getArguments().getString(ARG_TITLE, "Tipo de Eleição");
            binding.txtTitle.setText(title);
        }

        binding.btnEscrever.setOnClickListener(v -> navigateToAtaActivity());
        populateDropdowns();
    }

    private void populateDropdowns() {
        // Populate regions
        populateSpinner(binding.autoCompleteRegiao, regiaoMap.getRegiao(), "Selecione a Região");
        setupCascadingDropdowns();
    }

    private void setupCascadingDropdowns() {
        // Region -> Circulo
        binding.autoCompleteRegiao.setOnItemClickListener((parent, view, position, id) -> {
            String selectedRegiao = (String) parent.getItemAtPosition(position);
            List<String> circulos = circuloMap.getCirculos(selectedRegiao);
            populateSpinner(binding.autoCompleteCirculo, circulos != null ? circulos : new ArrayList<>(), "Selecione o Círculo");
            clearLowerDropdowns(binding.autoCompleteSetor, binding.autoCompleteDistrito, binding.autoCompleteTabanca, binding.autoCompleteMesa);
        });

        // Circulo -> Setor
        binding.autoCompleteCirculo.setOnItemClickListener((parent, view, position, id) -> {
            String selectedCirculo = (String) parent.getItemAtPosition(position);
            List<String> setores = setorMap.getSetores(selectedCirculo);
            populateSpinner(binding.autoCompleteSetor, setores != null ? setores : new ArrayList<>(), "Selecione o Setor");
            clearLowerDropdowns(binding.autoCompleteDistrito, binding.autoCompleteTabanca, binding.autoCompleteMesa);
        });

        // Setor -> Distrito
        binding.autoCompleteSetor.setOnItemClickListener((parent, view, position, id) -> {
            String selectedSetor = (String) parent.getItemAtPosition(position);
            List<String> distritos = distritoMap.getDistritos(selectedSetor);
            populateSpinner(binding.autoCompleteDistrito, distritos != null ? distritos : new ArrayList<>(), "Selecione o Distrito");
            clearLowerDropdowns(binding.autoCompleteTabanca, binding.autoCompleteMesa);
        });

        // Distrito -> Tabanca
        binding.autoCompleteDistrito.setOnItemClickListener((parent, view, position, id) -> {
            String selectedDistrito = (String) parent.getItemAtPosition(position);
            List<String> tabancas = tabancaMap.getTabancas(selectedDistrito);
            populateSpinner(binding.autoCompleteTabanca, tabancas != null ? tabancas : new ArrayList<>(), "Selecione a Tabanca");
            binding.autoCompleteMesa.setText("");
        });

        // Tabanca -> Mesa
        binding.autoCompleteTabanca.setOnItemClickListener((parent, view, position, id) -> {
            String selectedTabanca = (String) parent.getItemAtPosition(position);
            List<String> mesas = mesaMap.getMesas(selectedTabanca);
            populateSpinner(binding.autoCompleteMesa, mesas != null ? mesas : new ArrayList<>(), "Selecione a Mesa");
        });
    }

    private void populateSpinner(android.widget.AutoCompleteTextView spinner, List<String> items, String placeholder) {
        if (items == null || items.isEmpty()) {
            items = Arrays.asList(placeholder);
        }

        CustomDropdownAdapter adapter = new CustomDropdownAdapter(
                requireContext(),
                items
        );
        spinner.setAdapter(adapter);
        spinner.setText("", false);

        spinner.setDropDownBackgroundDrawable(createDropdownBackground());
    }
    private android.graphics.drawable.Drawable createDropdownBackground() {
        android.graphics.drawable.GradientDrawable drawable = new android.graphics.drawable.GradientDrawable();
        drawable.setColor(requireContext().getColor(R.color.light_sand));
        drawable.setCornerRadius(32f);
        return drawable;
    }

    private void clearLowerDropdowns(android.widget.AutoCompleteTextView... spinners) {
        for (android.widget.AutoCompleteTextView spinner : spinners) {
            spinner.setText("");
            spinner.setAdapter(new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_dropdown_item_1line,
                    new ArrayList<>()
            ));
        }
    }

    private void clearLowerDropdowns() {
        clearLowerDropdowns(
                binding.autoCompleteCirculo,
                binding.autoCompleteSetor,
                binding.autoCompleteDistrito,
                binding.autoCompleteMesa
        );
    }

    private String getMesaValue() {
        return binding.autoCompleteMesa.getText().toString().trim();
    }

    private boolean validateForm() {
        String regiao = binding.autoCompleteRegiao.getText().toString();
        String circulo = binding.autoCompleteCirculo.getText().toString();
        String setor = binding.autoCompleteSetor.getText().toString();
        String distrito = binding.autoCompleteDistrito.getText().toString();
        String tabanca = binding.autoCompleteTabanca.getText().toString();
        String mesa = binding.autoCompleteMesa.getText().toString();

        return !regiao.isEmpty() && regiaoMap.isValidRegiao(regiao) &&
                !circulo.isEmpty() && circuloMap.isValidCirculo(regiao, circulo) &&
                !setor.isEmpty() && setorMap.isValidSetor(circulo, setor) &&
                !distrito.isEmpty() && distritoMap.isValidDistrito(setor, distrito) &&
                !tabanca.isEmpty() && tabancaMap.isValidTabanca(distrito, tabanca) &&
                !mesa.isEmpty() && mesaMap.isValidMesa(tabanca, mesa);
    }

    private void navigateToAtaActivity() {
        // Validate form before proceeding
        if (!validateForm()) {
            showErrorMessage("Por favor, preencha todos os campos corretamente");
            return;
        }

        String mesa = getMesaValue();
        String tipoEleicao = binding.txtTitle.getText().toString();
        String regiao = binding.autoCompleteRegiao.getText().toString();
        String circulo = binding.autoCompleteCirculo.getText().toString();
        String setor = binding.autoCompleteSetor.getText().toString();
        String distrito = binding.autoCompleteDistrito.getText().toString();
        String tabanca = binding.autoCompleteTabanca.getText().toString();

        int inscritos = mesaMap.getInscritosForMesa(tabanca, mesa);

        Intent intent = new Intent(requireContext(), AtaActivity.class);
        intent.putExtra("tipo_eleicao", tipoEleicao);
        intent.putExtra("regiao", regiao);
        intent.putExtra("circulo", circulo);
        intent.putExtra("setor", setor);
        intent.putExtra("distrito", distrito);
        intent.putExtra("tabanca", tabanca);
        intent.putExtra("mesa", mesa);
        intent.putExtra("inscritos", String.valueOf(inscritos));
        startActivity(intent);
        dismiss();
    }

    private void showErrorMessage(String message) {
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), message, android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupWindowDimension();
    }

    private void setupWindowDimension() {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int desireWidth = (int) (450 * getResources().getDisplayMetrics().density);

        ViewGroup.LayoutParams params = binding.getRoot().getLayoutParams();
        if (params == null) {
            params = new ViewGroup.LayoutParams(
                    screenWidth < desireWidth ? ViewGroup.LayoutParams.MATCH_PARENT : desireWidth,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );
        } else {
            params.width = screenWidth < desireWidth ? ViewGroup.LayoutParams.MATCH_PARENT : desireWidth;
            params.height = ViewGroup.LayoutParams.MATCH_PARENT;
        }
        binding.getRoot().setLayoutParams(params);
    }
}