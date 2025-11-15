package com.example.sirep.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.sirep.Adapter.GestaoEleicaoAdapter;
import com.example.sirep.Modal.EleicaoModal;
import com.example.sirep.Model.GestaoEleicaoModel;
import com.example.sirep.R;
import com.example.sirep.databinding.FragmentGestaoEleicaoBinding;

import java.util.ArrayList;

public class GestaoEleicaoFragment extends Fragment implements GestaoEleicaoAdapter.OnGestaoEleicaoClickListerner{

    private FragmentGestaoEleicaoBinding binding;
    private GestaoEleicaoAdapter adapter;
    private ArrayList<GestaoEleicaoModel> modelArrayList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentGestaoEleicaoBinding.inflate(getLayoutInflater(), container, false);
        init();
        return binding.getRoot();
    }

    private void init() {
        modelArrayList = new ArrayList<>();
        //LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        binding.cardGestaoPessoal.setHasFixedSize(true);
        int spanCount = getResources().getInteger(R.integer.grid_span_count);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), spanCount);
        binding.cardGestaoPessoal.setLayoutManager(gridLayoutManager);
        populate(modelArrayList);
        adapter = new GestaoEleicaoAdapter(getContext(), modelArrayList, this);
        binding.cardGestaoPessoal.setAdapter(adapter);
    }

    private void populate(ArrayList<GestaoEleicaoModel> modelArrayList) {
        modelArrayList.clear();
        modelArrayList.add(new GestaoEleicaoModel(
                R.drawable.ic_eleicao,
                "Presidencial",
                "Gestão de eleições presidencial"
        ));
        modelArrayList.add(new GestaoEleicaoModel(
                R.drawable.ic_eleicao,
                "Legislativa",
                "Gestão de eleições legislativa"
        ));

    }
    @Override
    public void OnClick(GestaoEleicaoModel gestaoEleicaoModel) {
        String opcao = gestaoEleicaoModel.getCardTitulo();
        EleicaoModal dialog = EleicaoModal.newInstance(opcao);
        if ("Presidencial".equalsIgnoreCase(opcao)) {
            dialog.show(getChildFragmentManager(), "EleicaoModal");
        } else if (opcao.equals("Legislativa")) {
            dialog.show(getChildFragmentManager(), "EleicaoModal");
        }
    }
}