package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.CirculoModel;
import com.example.sirep.Model.SetorModel;

import java.util.List;

@Dao
public interface SetorDao {
    @Insert
    long insert(SetorModel setorModel);

    @Update
    void updateSetor(SetorModel setorModel);

    @Query("SELECT * FROM setor")
    List<SetorModel> getAll();

    @Query("SELECT * FROM setor WHERE cir_id = :circuloId")
    List<SetorModel> getByCirculo(int circuloId);

    @Query("SELECT * FROM setor WHERE isSynced = 0")
    List<SetorModel> getUnsyncedSetor();

    @Query("UPDATE setor SET isSynced = 1, serverId = :serverId WHERE set_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM setor WHERE serverId = :serverId")
    SetorModel getByServerId(String serverId);
}
