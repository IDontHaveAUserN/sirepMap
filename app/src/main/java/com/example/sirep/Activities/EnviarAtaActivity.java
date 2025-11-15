package com.example.sirep.Activities;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.Settings;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sirep.Modal.ConfirmarFechamentoModal;
import com.example.sirep.Modal.UssdStyleModal;
import com.example.sirep.R;
import com.example.sirep.databinding.ActivityEnviarAtaBinding;
import com.yalantis.ucrop.UCrop;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class EnviarAtaActivity extends AppCompatActivity implements ConfirmarFechamentoModal.ConfirmarFechamentoListener {

    private ActivityEnviarAtaBinding binding;
    private String currentPhotoPath;
    private boolean isFirstCreation = true;
    private static final String CHANNEL_ID = "canal_ata";
    private static final int NOTIFICATION_ID = 1;
    private static final int PENDING_INTENT_REQUEST_CODE = 100;

    // Flags para controlar quando mostrar notificação
    private boolean isEditingImage = false;
    private boolean isViewingImage = false;
    private boolean shouldShowNotification = true;

    // Activity Result Launchers
    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            carregarEEditarImagem();
                        }
                    });

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(),
                    isGranted -> {
                        if (isGranted) {
                            abrirCamara();
                        } else {
                            Toast.makeText(this, "Permissão da câmera negada", Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityEnviarAtaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupEdgeToEdge();
        setupBackPressedCallbacks();
        criarCanalNotificacao();
        verificarEPedirPermissaoNotificacao();
        setupHeaderData();
        setupClickListeners();
    }

    private void setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setupHeaderData() {
        String mesa = getIntent().getStringExtra("mesa");
        String inscritos = getIntent().getStringExtra("inscritos");
        preencherDadosCabecalho(mesa, inscritos);
    }

    private void setupClickListeners() {
        binding.btnRecapturar.setOnClickListener(v -> verificarPermissoes());
        binding.btnEnviarAta.setOnClickListener(v -> {
            if (currentPhotoPath == null) {
                Toast.makeText(this, "Para a finalização do processo é obrigatório adicionar Ata física", Toast.LENGTH_SHORT).show();
            } else {
                mostrarUssdStyleModal();
            }
        });

        binding.imageViewPreview.setOnClickListener(v -> {
            if (currentPhotoPath != null) {
                iniciarEdicaoImagem();
            } else {
                Toast.makeText(this, "Nenhuma foto disponível para editar", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // === CAMERA & IMAGE METHODS ===
    private void verificarPermissoes() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            abrirCamara();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void abrirCamara() {
        isEditingImage = true; // impede notificação indevida
        shouldShowNotification = false;

        limparImagemAnterior();
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
            File photoFile = criarFicheiroImagem();
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.example.sirep.fileprovider", photoFile);
                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                cameraLauncher.launch(cameraIntent);
            }
        } else {
            Toast.makeText(this, "Nenhum app de câmera encontrado", Toast.LENGTH_SHORT).show();
        }
    }

    private File criarFicheiroImagem() {
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            String imageFileName = "ATA_" + timeStamp;
            File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);

            File image = File.createTempFile(imageFileName, ".jpg", storageDir);
            currentPhotoPath = image.getAbsolutePath();
            return image;
        } catch (IOException e) {
            Toast.makeText(this, "Erro ao criar arquivo", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    private void carregarEEditarImagem() {
        if (currentPhotoPath != null) {
            File photoFile = new File(currentPhotoPath);
            if (photoFile.exists()) {
                try {
                    Uri sourceUri = FileProvider.getUriForFile(this,
                            "com.example.sirep.fileprovider", photoFile);
                    iniciarUCrop(sourceUri);
                } catch (Exception e) {
                    Toast.makeText(this, "Erro ao carregar imagem: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Arquivo de imagem não encontrado", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Caminho da foto não disponível", Toast.LENGTH_SHORT).show();
        }
    }

    private void limparImagemAnterior() {
        currentPhotoPath = null;
        binding.imageViewPreview.setImageDrawable(null);
        binding.descricaoAnexoAta.setVisibility(GONE);
    }

    // === UCROP IMAGE EDITING METHODS ===
    private void iniciarUCrop(Uri sourceUri) {
        isEditingImage = true;
        shouldShowNotification = false;

        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String fileName = "ATA_EDITADA_" + timeStamp + ".jpg";
        File destinationFile = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), fileName);
        Uri destinationUri = Uri.fromFile(destinationFile);

        UCrop.Options options = new UCrop.Options();
        options.setCompressionQuality(90);
        options.setHideBottomControls(false);
        options.setFreeStyleCropEnabled(true);
        options.setShowCropGrid(true);
        options.setStatusBarColor(ContextCompat.getColor(this, R.color.green));
        options.setToolbarColor(ContextCompat.getColor(this, R.color.green));
        options.setToolbarWidgetColor(ContextCompat.getColor(this, R.color.white));
        options.withMaxResultSize(3000, 2000);

        options.setCropFrameStrokeWidth(3);
        options.setCropGridStrokeWidth(3);

        UCrop.of(sourceUri, destinationUri)
                .withOptions(options)
                .useSourceImageAspectRatio()
                .start(this);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == UCrop.REQUEST_CROP) {
            isEditingImage = false;
            shouldShowNotification = true;
            final Uri resultUri = UCrop.getOutput(data);
            if (resultUri != null) {
                currentPhotoPath = resultUri.getPath();
                carregarImagem();
            }
        } else if (resultCode == UCrop.RESULT_ERROR) {
            final Throwable cropError = UCrop.getError(data);
            Toast.makeText(this, "Erro ao editar imagem: " + cropError.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void iniciarEdicaoImagem() {
        isEditingImage = true;
        File photoFile = new File(currentPhotoPath);
        if (photoFile.exists()) {
            Uri sourceUri = FileProvider.getUriForFile(this,
                    "com.example.sirep.fileprovider", photoFile);
            iniciarUCrop(sourceUri);
        }
    }

    private void carregarImagem() {
        if (currentPhotoPath != null) {
            Bitmap bitmap = capturarOrientacaoImagem(currentPhotoPath);
            if (bitmap != null) {
                binding.imageViewPreview.setImageBitmap(bitmap);
                binding.imageViewPreview.setScaleType(ImageView.ScaleType.CENTER_CROP);
                binding.descricaoAnexoAta.setVisibility(VISIBLE);
                binding.descricaoAnexoAta.setText("Clique na imagem para editar ou verificar se está legível");
            } else {
                binding.descricaoAnexoAta.setVisibility(GONE);
            }
        }
    }

    private Bitmap capturarOrientacaoImagem(String photoPath) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 2;
            Bitmap bitmap = BitmapFactory.decodeFile(photoPath, options);
            if (bitmap == null) return null;

            ExifInterface exif = new ExifInterface(photoPath);
            int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);

            Matrix matrix = new Matrix();
            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    matrix.postRotate(90);
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    matrix.postRotate(180);
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    matrix.postRotate(270);
                    break;
                default:
                    return bitmap;
            }

            Bitmap rotatedBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            bitmap.recycle();
            return rotatedBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return BitmapFactory.decodeFile(photoPath);
        }
    }

    // === HEADER & UI METHODS ===
    private void preencherDadosCabecalho(String mesa, String inscritos) {
        binding.textMesa.setText(mesa != null ? mesa : "MesaModel 001");
        if (inscritos != null && !inscritos.isEmpty() && !inscritos.equals("0")) {
            binding.textTotalEleitores.setText("Total de eleitores: " + inscritos);
        } else {
            binding.textTotalEleitores.setText("Total de eleitores: 200");
        }
        binding.textVotosValidos.setText("Votos válidos: 0");
    }

    // === MODAL & NAVIGATION METHODS ===
    private void mostrarUssdStyleModal() {
        // Quando o processo é concluído, evitar notificações
        shouldShowNotification = false;

        UssdStyleModal modal = new UssdStyleModal();
        modal.show(getSupportFragmentManager(), "UssdStyleModal");

        new Handler().postDelayed(() -> {
            modal.mostrarResultado("Ata anexada com sucesso!", true);
            new Handler().postDelayed(() -> {
                shouldShowNotification = false; // Garantir que não mostra notificação
                finish();
            }, 2000);
        }, 3000);
    }

    private void abrirVisualizadorAta() {
        if (currentPhotoPath == null) {
            Toast.makeText(this, "Nenhuma foto disponível", Toast.LENGTH_SHORT).show();
            return;
        }

        isViewingImage = true;
        File photoFile = new File(currentPhotoPath);
        if (!photoFile.exists()) return;

        Uri photoURI = FileProvider.getUriForFile(this,
                "com.example.sirep.fileprovider", photoFile);

        Intent intent = new Intent(this, VisualizadorAtaActivity.class);
        intent.putExtra("image_uri", photoURI.toString());
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(intent);
    }

    // === NOTIFICATION METHODS ===
    private void criarCanalNotificacao() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            String channelName = "Avisos de Envio de Ata";
            String channelDesc = "Notificações para lembrar o envio da ata";

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    channelName,
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription(channelDesc);
            channel.setLockscreenVisibility(NotificationCompat.VISIBILITY_PUBLIC);

            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private void verificarEPedirPermissaoNotificacao() {
        // Só é necessário pedir permissão a partir do Android 13 (TIRAMISU)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                // Solicita a permissão via launcher padrão
                requestPermissionLauncherNotificacao.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        } else {
            // Em versões anteriores, basta criar o canal
            criarCanalNotificacao();
        }
    }

    private final ActivityResultLauncher<String> requestPermissionLauncherNotificacao =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    criarCanalNotificacao();
                } else {
                    Toast.makeText(this, "As notificações estão desativadas. Você pode ativá-las nas configurações do app.", Toast.LENGTH_SHORT).show();
                }
            });


    private PendingIntent criarPendingIntent() {
        Intent intent = new Intent(this, EnviarAtaActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);


        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            flags |= PendingIntent.FLAG_IMMUTABLE;
        }

        return PendingIntent.getActivity(this, PENDING_INTENT_REQUEST_CODE, intent, flags);
    }

    private void mostrarNotificacao(String titulo, String mensagem) {
        if (!temPermissaoNotificacao()) return;

        PendingIntent pendingIntent = criarPendingIntent();

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, CHANNEL_ID)
                        .setSmallIcon(R.drawable.ic_error)
                        .setContentTitle(titulo)
                        .setContentText(mensagem)
                        .setContentIntent(pendingIntent)
                        .setAutoCancel(true)
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                        .addAction(R.drawable.ic_error, "Continuar Processo", pendingIntent);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        try {
            notificationManager.notify(NOTIFICATION_ID, builder.build());
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }

    private void cancelarNotificacao() {
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        notificationManager.cancel(NOTIFICATION_ID);
    }

    private boolean temPermissaoNotificacao() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    == PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    // === LIFECYCLE METHODS ===

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("currentPhotoPath", currentPhotoPath);
        outState.putBoolean("shouldShowNotification", shouldShowNotification);
        outState.putBoolean("isEditingImage", isEditingImage);
        outState.putBoolean("isViewingImage", isViewingImage);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        currentPhotoPath = savedInstanceState.getString("currentPhotoPath");
        shouldShowNotification = savedInstanceState.getBoolean("shouldShowNotification", true);
        isEditingImage = savedInstanceState.getBoolean("isEditingImage", false);
        isViewingImage = savedInstanceState.getBoolean("isViewingImage", false);

        // Recarrega imagem se já existia
        if (currentPhotoPath != null) {
            carregarImagem();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        cancelarNotificacao();

        // Se a activity voltou do UCrop, aguardar confirmação antes de reativar notificações
        if (!isFinishing()) {
            // Só reativar se não estiver editando ou visualizando
            if (!isEditingImage && !isViewingImage) {
                shouldShowNotification = true;
            } else {
                shouldShowNotification = false;
            }
        }
    }



    @Override
    protected void onPause() {
        super.onPause();
        // Só mostrar notificação se não estiver editando/visualizando e não estiver fechando
        if (!isFinishing() && !isChangingConfigurations() && shouldShowNotification && !isEditingImage && !isViewingImage) {
            mostrarNotificacao("Envio de Ata Pendente",
                    "Conclua o processo antes de sair da tela. Toque para continuar.");
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Só mostrar notificação se não estiver editando/visualizando e não estiver fechando
        if (!isFinishing() && shouldShowNotification && !isEditingImage && !isViewingImage) {
            mostrarNotificacao("Envio de Ata Pendente",
                    "Conclua o processo antes de sair da tela. Toque para continuar.");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // No onDestroy, verificar se foi um fechamento normal ou interrupção
        if (!isChangingConfigurations() && shouldShowNotification) {
            mostrarNotificacao("Envio de Ata Pendente",
                    "Processo de envio de ata foi interrompido. Toque para retomar.");
        }
        binding = null;
    }

    // === BACK PRESS HANDLING ===
    private void setupBackPressedCallbacks() {
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (!isFirstCreation) {
                    Toast.makeText(EnviarAtaActivity.this,
                            "Conclua o processo antes de sair da tela.", Toast.LENGTH_SHORT).show();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    public void onUserInteraction() {
        super.onUserInteraction();
        isFirstCreation = false;
    }

    // === CONFIRMAR FECHAMENTO MODAL METHODS ===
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
}