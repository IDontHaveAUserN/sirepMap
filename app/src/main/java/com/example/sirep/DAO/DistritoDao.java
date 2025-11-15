package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.DistritoModel;

import java.util.List;
@Dao
public interface DistritoDao {
    @Insert
    long insert(DistritoModel distritoModel);

    @Update
    void updateDistrito(DistritoModel distritoModel);

    @Query("SELECT * FROM distrito")
    List<DistritoModel> getAll();
    @Query("SELECT * FROM distrito WHERE dist_id = :id")
    DistritoModel getById(int id);
    @Query("SELECT * FROM distrito WHERE set_id = :setorId")
    List<DistritoModel> getBySetor(int setorId);
    @Query("SELECT * FROM distrito WHERE isSynced = 0")
    List<DistritoModel> getUnsyncedDistrito();

    @Query("UPDATE distrito SET isSynced = 1, serverId = :serverId WHERE dist_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM distrito WHERE serverId = :serverId")
    DistritoModel getByServerId(String serverId);
}
