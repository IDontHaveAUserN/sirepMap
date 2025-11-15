package com.example.sirep.Modal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Gravity;
import android.view.ViewGroup.LayoutParams;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.sirep.R;
import com.example.sirep.databinding.ModalUssdStyleBinding;

public class UssdStyleModal extends DialogFragment {

    private ModalUssdStyleBinding binding;

    // Constantes para as chaves dos argumentos
    private static final String ARG_MENSAGEM = "mensagem";
    private static final String ARG_MOSTRAR_LOADING = "mostrarLoading";

    // Método para criar nova instância com arguments
    public static UssdStyleModal newInstance(String mensagem, boolean mostrarLoading) {
        UssdStyleModal fragment = new UssdStyleModal();
        Bundle args = new Bundle();
        args.putString(ARG_MENSAGEM, mensagem);
        args.putBoolean(ARG_MOSTRAR_LOADING, mostrarLoading);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            // Define o tamanho e a posição do modal
            getDialog().getWindow().setLayout(
                    LayoutParams.MATCH_PARENT,
                    LayoutParams.WRAP_CONTENT
            );
            getDialog().getWindow().setGravity(Gravity.BOTTOM);
            getDialog().getWindow().setDimAmount(0.5f);

            // Ajusta margens/padding do conteúdo
            View view = getDialog().findViewById(android.R.id.content);
            if (view != null) {
                int marginHorizontal = (int) (16 * getResources().getDisplayMetrics().density);
                int marginBottom = (int) (32 * getResources().getDisplayMetrics().density);
                view.setPadding(marginHorizontal, 0, marginHorizontal, marginBottom);
            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = ModalUssdStyleBinding.inflate(inflater, container, false);

        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        setCancelable(false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String mensagem = getArguments().getString(ARG_MENSAGEM, "");
            boolean mostrarLoading = getArguments().getBoolean(ARG_MOSTRAR_LOADING, false);

            if (!mensagem.isEmpty()) {
                binding.textMensagem.setText(mensagem);
            }

            if (mostrarLoading) {
                binding.progressBar.setVisibility(View.VISIBLE);
                binding.imageResultado.setVisibility(View.GONE);
            }
        }
    }

    public void mostrarResultado(String mensagemFinal, boolean sucesso) {
        if (binding == null) return;

        binding.progressBar.setVisibility(View.GONE);
        binding.textMensagem.setText(mensagemFinal);
        binding.imageResultado.setVisibility(View.VISIBLE);

        if (sucesso) {
            binding.imageResultado.setImageResource(R.drawable.ic_success);
            setCancelable(false);
        } else {
            binding.imageResultado.setImageResource(R.drawable.ic_error);
            setCancelable(true);

            // Permite fechar ao clicar fora ou na própria view
            View view = getView();
            if (view != null) {
                view.setOnClickListener(v -> dismissAllowingStateLoss());
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}