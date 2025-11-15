package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.MesaModel;

import java.util.List;

@Dao
public interface MesaDAO {
    @Insert
    long insert(MesaModel mesaModel);

    @Update
    void updateMesa(MesaModel mesaModel);

    @Query("SELECT * FROM mesa")
    List<MesaModel> getAll();

    @Query("SELECT * FROM mesa WHERE mesa_id = :id")
    MesaModel getById(int id);

    @Query("SELECT * FROM mesa WHERE tabanca_id = :tabancaId")
    List<MesaModel> getByDistrito(int tabancaId);

    @Query("SELECT * FROM mesa WHERE isSynced = 0")
    List<MesaModel> getUnsyncedMesa();

    @Query("UPDATE mesa SET isSynced = 1, serverId = :serverId WHERE mesa_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM mesa WHERE serverId = :serverId")
    MesaModel getByServerId(String serverId);
}