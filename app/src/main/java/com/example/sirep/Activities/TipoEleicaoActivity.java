package com.example.sirep.Activities;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.sirep.Adapter.GestaoEleicaoAdapter;
import com.example.sirep.Fragment.GestaoEleicaoFragment;
import com.example.sirep.Model.GestaoEleicaoModel;
import com.example.sirep.R;
import com.example.sirep.databinding.ActivityTipoEleicaoBinding;

import java.util.ArrayList;

public class TipoEleicaoActivity extends AppCompatActivity{
    private ActivityTipoEleicaoBinding binding;
    private GestaoEleicaoAdapter adapter;
    private ArrayList<GestaoEleicaoModel> modelArrayList;
    private boolean isLoading = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityTipoEleicaoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setSupportActionBar(binding.toolbar);
        init();
    }
    public void init() {
        modelArrayList = new ArrayList<>();

        Fragment fragment = new GestaoEleicaoFragment();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_gestao_eleicao, fragment)
                .commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar_main, menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.opcao) {
            showCustomPopupMenu();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showCustomPopupMenu() {
        PopupMenu popupMenu = new PopupMenu(this, binding.toolbar.findViewById(R.id.opcao));

        popupMenu.getMenuInflater().inflate(R.menu.popup_menu_itens, popupMenu.getMenu());

        // Aplicar estilo personalizado (para Android API 21+)
        try {
            @SuppressLint("PrivateApi")
            java.lang.reflect.Field field = popupMenu.getClass().getDeclaredField("mPopup");
            field.setAccessible(true);
            Object menuPopupHelper = field.get(popupMenu);
            Class<?> classPopupHelper = Class.forName(menuPopupHelper.getClass().getName());
            java.lang.reflect.Method setForceShowIcon = classPopupHelper.getMethod("setForceShowIcon", boolean.class);
            setForceShowIcon.invoke(menuPopupHelper, true);
        } catch (Exception e) {
            e.printStackTrace();
        }

        popupMenu.setOnMenuItemClickListener(menuItem -> {
            int id = menuItem.getItemId();
            if (id == R.id.action_historico) {
                Toast.makeText(this, "Ainda não existe nenhum histórico", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_anexo) {
                Toast.makeText(this, "Ainda não existe nenhum anexo", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });

        popupMenu.show();
    }
}