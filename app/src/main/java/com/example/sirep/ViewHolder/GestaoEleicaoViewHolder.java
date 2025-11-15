package com.example.sirep.ViewHolder;

import androidx.recyclerview.widget.RecyclerView;

import com.example.sirep.Adapter.GestaoEleicaoAdapter;
import com.example.sirep.Model.GestaoEleicaoModel;
import com.example.sirep.databinding.RecyclerviewTipoEleicaoBinding;

public class GestaoEleicaoViewHolder extends RecyclerView.ViewHolder {
    private final RecyclerviewTipoEleicaoBinding binding;
    public GestaoEleicaoViewHolder(RecyclerviewTipoEleicaoBinding viewBinding) {
        super(viewBinding.getRoot());
        this.binding = viewBinding;
    }

    public void gestaoEleicaoViewHolder(GestaoEleicaoModel model, GestaoEleicaoAdapter.OnGestaoEleicaoClickListerner listerner){
        binding.cardIcon.setImageResource(model.getCardIcon());
        binding.tituloGestaoPessoal.setText(model.getCardTitulo());
        binding.descricaoGestaoPessoal.setText(model.getCardDescricao());

        binding.getRoot().setOnClickListener(v -> listerner.OnClick(model));
    }
}
