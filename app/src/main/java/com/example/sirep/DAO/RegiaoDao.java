package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.RegiaoModel;

import java.util.List;

@Dao
public interface RegiaoDao {
    @Insert
    long insert(RegiaoModel regiaoModel);

    @Update
    void updateRegiao(RegiaoModel regiaoModel);

    @Query("SELECT * FROM regiao")
    List<RegiaoModel> getAll();

    @Query("SELECT * FROM regiao WHERE isSynced = 0")
    List<RegiaoModel> getUnsyncedRegiao();

    @Query("UPDATE regiao SET isSynced = 1, serverId = :serverId WHERE reg_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM regiao WHERE serverId = :serverId")
    RegiaoModel getByServerId(String serverId);
}
