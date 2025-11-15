package com.example.sirep.Activities;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sirep.R;
import com.example.sirep.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /*if (binding.email.getEditText().getText().toString().equals("Admin") && binding.passwordLogin.getEditText().getText().toString().equals("123")) {
                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else if (binding.email.getEditText().getText().toString().equals("Mesa") && binding.passwordLogin.getEditText().getText().toString().equals("123")) {
                    startActivity(new Intent(LoginActivity.this, TipoEleicaoActivity.class));
                    finish();
                }*/
                startActivity(new Intent(LoginActivity.this, TipoEleicaoActivity.class));
                finish();
            }
        });
    }
}