package com.example.sirep.Data;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.sirep.DAO.AtaDAO;
import com.example.sirep.DAO.CirculoDao;
import com.example.sirep.DAO.DistritoDao;
import com.example.sirep.DAO.MesaDAO;
import com.example.sirep.DAO.RegiaoDao;
import com.example.sirep.DAO.SetorDao;
import com.example.sirep.DAO.TabancaDao;
import com.example.sirep.DAO.TipoEleicaoDao;
import com.example.sirep.Model.AtaModel;
import com.example.sirep.Model.CirculoModel;
import com.example.sirep.Model.DistritoModel;
import com.example.sirep.Model.MesaModel;
import com.example.sirep.Model.RegiaoModel;
import com.example.sirep.Model.SetorModel;
import com.example.sirep.Model.TabancaModel;
import com.example.sirep.Model.TipoEleicaoModel;

@Database(entities = {
        TipoEleicaoModel.class,
        RegiaoModel.class,
        CirculoModel.class,
        SetorModel.class,
        DistritoModel.class,
        TabancaModel.class,
        MesaModel.class,
        AtaModel.class
}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract TipoEleicaoDao tipoEleicaoDao();
    public abstract RegiaoDao regiaoDao();
    public abstract CirculoDao circuloDao();
    public abstract SetorDao setorDao();
    public abstract DistritoDao distritoDao();
    public abstract TabancaDao tabancaDao();
    public abstract MesaDAO mesaDao();
    public abstract AtaDAO ataDao();
}