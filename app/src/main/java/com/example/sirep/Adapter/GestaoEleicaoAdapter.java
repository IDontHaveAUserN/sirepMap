package com.example.sirep.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sirep.Model.GestaoEleicaoModel;
import com.example.sirep.ViewHolder.GestaoEleicaoViewHolder;
import com.example.sirep.databinding.RecyclerviewTipoEleicaoBinding;

import java.util.List;

public class GestaoEleicaoAdapter extends RecyclerView.Adapter<GestaoEleicaoViewHolder> {
    private final Context context;
    private final List<GestaoEleicaoModel> gestaoEleicaoModelList;
    private final OnGestaoEleicaoClickListerner listerner;

    public interface OnGestaoEleicaoClickListerner {
        void OnClick(GestaoEleicaoModel gestaoPessoalModel);
    }

    public GestaoEleicaoAdapter(Context context, List<GestaoEleicaoModel> modelList, OnGestaoEleicaoClickListerner listener) {
        this.context = context;
        this.gestaoEleicaoModelList = modelList;
        this.listerner = listener;
    }

    @NonNull
    @Override
    public GestaoEleicaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        RecyclerviewTipoEleicaoBinding binding = RecyclerviewTipoEleicaoBinding.inflate(layoutInflater, parent, false);
        return new GestaoEleicaoViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull GestaoEleicaoViewHolder holder, int position) {
        holder.gestaoEleicaoViewHolder(gestaoEleicaoModelList.get(position), listerner);
    }

    @Override
    public int getItemCount(){
        return gestaoEleicaoModelList.size();
    }
}
