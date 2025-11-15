package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.CirculoModel;
import com.example.sirep.Model.RegiaoModel;
import com.example.sirep.Model.SetorModel;

import java.util.List;

@Dao
public interface CirculoDao {
    @Insert
    long insert(CirculoModel circuloModel);

    @Update
    void updateCirculo(CirculoModel circuloModel);

    @Query("SELECT * FROM circulo")
    List<CirculoModel> getAll();

    @Query("SELECT * FROM circulo WHERE reg_id = :regiaoId")
    List<CirculoModel> getByRegiao(int regiaoId);

    @Query("SELECT * FROM circulo WHERE isSynced = 0")
    List<CirculoModel> getUnsyncedCirculo();

    @Query("UPDATE circulo SET isSynced = 1, serverId = :serverId WHERE cir_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM circulo WHERE serverId = :serverId")
    CirculoModel getByServerId(String serverId);
}
