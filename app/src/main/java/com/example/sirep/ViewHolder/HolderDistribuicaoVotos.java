package com.example.sirep.ViewHolder;

import androidx.recyclerview.widget.RecyclerView;

import com.example.sirep.Model.ModelDistribuicaoVotos;
import com.example.sirep.databinding.RecyclerviewDistribuicaoVotoBinding;

public class HolderDistribuicaoVotos extends RecyclerView.ViewHolder {
    public final RecyclerviewDistribuicaoVotoBinding binding;

    public HolderDistribuicaoVotos(RecyclerviewDistribuicaoVotoBinding binding) {
        super(binding.getRoot());
        this.binding = binding;
    }

    public void getDistribuicaoVotos(ModelDistribuicaoVotos model){
        binding.position.setText(String.valueOf(model.getPosition()));
        //binding.avatar.setBackgroundResource(model.getAvatar());
        binding.name.setText(model.getName());
    }
}
