package com.example.sirep.Modal;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.sirep.databinding.ModalConfirmarAtaBinding;

public class ConfirmarAtaModal extends DialogFragment {
    private ModalConfirmarAtaBinding binding;

    private ConfirmarAtaListiner listener;

    public interface ConfirmarAtaListiner {
        void onCancelar();

        void onConfirmar();
    }

    public static ConfirmarAtaModal newInstance() {
        return new ConfirmarAtaModal();
    }

    public void setListener(ConfirmarAtaListiner listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ModalConfirmarAtaBinding.inflate(getLayoutInflater(), container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnCancar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancelar();
            }
            dismiss();
        });

        binding.btnConfirmar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onConfirmar();
            }
            dismiss();
        });

        setCancelable(false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            float density = getResources().getDisplayMetrics().density;
            int margin = (int) (16 * density); // 16dp → px
            int screenWidth = getResources().getDisplayMetrics().widthPixels;
            int width = screenWidth - (margin * 2);

            dialog.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

            // Fundo escurecido suave
            dialog.getWindow().setDimAmount(0.7f); // entre 0.0 (sem fundo) e 1.0 (totalmente escuro)
        }
    }
}
