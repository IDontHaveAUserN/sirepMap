package com.example.sirep.Activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.example.sirep.R;
import com.example.sirep.databinding.ActivityVisualizadorAtaBinding;

public class VisualizadorAtaActivity extends AppCompatActivity {

    private ActivityVisualizadorAtaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inflar o binding
        binding = ActivityVisualizadorAtaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadImage();
        setupClickListeners();
        setupPhotoView();

        // Entrar em modo imersivo automaticamente
        enterImmersiveMode();
    }

    private void loadImage() {
        // Obter a imagem do Intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("image_uri")) {
            String imageUriString = intent.getStringExtra("image_uri");
            if (imageUriString != null) {
                Uri imageUri = Uri.parse(imageUriString);
                loadImageFromUri(imageUri);
            }
        } else {
            // Caso não tenha imagem, mostrar mensagem e fechar
            Toast.makeText(this, "Nenhuma imagem para visualizar", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void loadImageFromUri(Uri imageUri) {
        try {
            // Conceder permissão de leitura temporária para o Glide
            grantUriPermission(getPackageName(), imageUri, Intent.FLAG_GRANT_READ_URI_PERMISSION);

            Glide.with(this)
                    .load(imageUri)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .error(R.drawable.ic_error) // Ícone de erro caso não carregue
                    .into(binding.photoView);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erro ao carregar imagem", Toast.LENGTH_SHORT).show();
        }
    }

    private void setupClickListeners() {
        binding.btnClose.setOnClickListener(v -> finish());

        binding.btnShare.setOnClickListener(v -> shareImage());

        // Botão de alternar modo imersivo
        //binding.btnImmersive.setOnClickListener(v -> toggleSystemUI());
    }

    private void shareImage() {
        try {
            Intent intent = getIntent();
            if (intent != null && intent.hasExtra("image_uri")) {
                String imageUriString = intent.getStringExtra("image_uri");
                Uri imageUri = Uri.parse(imageUriString);

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("image/jpeg");
                shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Partilhar imagem da ATA");

                startActivity(Intent.createChooser(shareIntent, "Partilhar imagem via"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erro ao partilhar imagem", Toast.LENGTH_SHORT).show();
        }
    }

    private void setupPhotoView() {
        // Configurações do PhotoView
        binding.photoView.setMaximumScale(10f); // Zoom máximo
        binding.photoView.setMediumScale(5f);   // Zoom médio
        binding.photoView.setMinimumScale(1f);  // Zoom mínimo

        // Permitir rotação com dois dedos
        binding.photoView.setRotationTo(0f);

        // Listener para clique único - alternar UI
        binding.photoView.setOnPhotoTapListener((view, x, y) -> {
            toggleSystemUI();
        });

        // Listener para clique longo - opções extras
        binding.photoView.setOnLongClickListener(v -> {
            // Pode adicionar menu contextual aqui
            return true;
        });
    }

    private void enterImmersiveMode() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
    }

    private void exitImmersiveMode() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_VISIBLE);
    }

    private void toggleSystemUI() {
        View decorView = getWindow().getDecorView();
        int uiOptions = decorView.getSystemUiVisibility();

        if ((uiOptions & View.SYSTEM_UI_FLAG_HIDE_NAVIGATION) != 0) {
            // Mostrar system UI
            exitImmersiveMode();
            binding.toolbar.setVisibility(View.VISIBLE);
            //binding.bottomBar.setVisibility(View.VISIBLE);
        } else {
            // Ocultar system UI (modo imersivo)
            enterImmersiveMode();
            binding.toolbar.setVisibility(View.GONE);
            //binding.bottomBar.setVisibility(View.GONE);
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            // Manter modo imersivo quando ganha foco
            enterImmersiveMode();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Garantir modo imersivo ao retornar
        enterImmersiveMode();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Limpar binding para evitar memory leaks
        binding = null;
    }
}