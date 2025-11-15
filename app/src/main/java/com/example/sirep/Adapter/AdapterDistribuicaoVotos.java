package com.example.sirep.Adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.example.sirep.Model.ModelDistribuicaoVotos;
import com.example.sirep.R;
import com.example.sirep.ViewHolder.HolderDistribuicaoVotos;
import com.example.sirep.databinding.RecyclerviewDistribuicaoVotoBinding;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdapterDistribuicaoVotos extends RecyclerView.Adapter<HolderDistribuicaoVotos> {
    private final Context context;
    private final List<ModelDistribuicaoVotos> modelList;
    private Map<Integer, String> voteValues = new HashMap<>();

    public AdapterDistribuicaoVotos(Context context, List<ModelDistribuicaoVotos> modelList) {
        this.context = context;
        this.modelList = modelList;
    }

    @NonNull
    @Override
    public HolderDistribuicaoVotos onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        RecyclerviewDistribuicaoVotoBinding binding =
                RecyclerviewDistribuicaoVotoBinding.inflate(inflater, parent, false);
        return new HolderDistribuicaoVotos(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull HolderDistribuicaoVotos holder, int position) {
        ModelDistribuicaoVotos model = modelList.get(position);
        holder.getDistribuicaoVotos(model);

        Glide.with(context)
                .load(model.getAvatar())
                .placeholder(R.drawable.ic_default_avatar)
                .apply(RequestOptions.circleCropTransform())
                .into(holder.binding.avatar);

        if (holder.binding.editTotal.getTag() instanceof TextWatcher) {
            holder.binding.editTotal.removeTextChangedListener((TextWatcher) holder.binding.editTotal.getTag());
        }

        String currentValue = voteValues.get(position);
        holder.binding.editTotal.setText(currentValue != null ? currentValue : "");

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                int adaterPosition = holder.getBindingAdapterPosition();
                if (adaterPosition != RecyclerView.NO_POSITION) {
                    voteValues.put(adaterPosition, s.toString());
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        };
        holder.binding.editTotal.addTextChangedListener(textWatcher);
        holder.binding.editTotal.setTag(textWatcher);
    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }

    public Map<Integer, String> getVoteValues() {
        return voteValues;
    }
}
