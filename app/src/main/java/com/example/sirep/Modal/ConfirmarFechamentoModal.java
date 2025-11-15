package com.example.sirep.Modal;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.sirep.databinding.ModalConfirmarFechamentoBinding;

public class ConfirmarFechamentoModal extends DialogFragment {
    private static final String ARG_TITULO = "titulo";
    private static final String ARG_DESCRICAO = "descricao";
    private ConfirmarFechamentoListener listener;
    private ModalConfirmarFechamentoBinding binding;

    public interface ConfirmarFechamentoListener {
        void onCancelarFechamento();
        void onConfirmarFechamento();
    }

    public static ConfirmarFechamentoModal newInstance(String titulo, String descricao) {
        ConfirmarFechamentoModal fragment = new ConfirmarFechamentoModal();
        Bundle args = new Bundle();
        args.putString(ARG_TITULO, titulo);
        args.putString(ARG_DESCRICAO, descricao);
        fragment.setArguments(args);
        return fragment;
    }

    public void setListener(ConfirmarFechamentoListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ModalConfirmarFechamentoBinding.inflate(getLayoutInflater(), container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        Bundle args = getArguments();
        if (args != null) {
            binding.tituloConfirmar.setText(args.getString(ARG_TITULO, "Confirmar fechamento"));
            binding.descricaoConfirmar.setText(args.getString(ARG_DESCRICAO, "Deseja realmente sair?\nAo clicar em confirmar o form será fechado."));
        }

        binding.btnTentarNovamente.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancelarFechamento();
            }
            dismiss();
        });

        binding.btnConfigurarServidor.setOnClickListener(v -> {
            if (listener != null) {
                listener.onConfirmarFechamento();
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

            // 🌙 Fundo escurecido suave
            dialog.getWindow().setDimAmount(0.7f); // entre 0.0 (sem fundo) e 1.0 (totalmente escuro)
        }
    }
}
