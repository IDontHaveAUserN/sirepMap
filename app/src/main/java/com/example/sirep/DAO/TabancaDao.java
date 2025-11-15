package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.TabancaModel;

import java.util.List;

@Dao
public interface TabancaDao {
    @Insert
    long insert(TabancaModel tabancaModel);

    @Update
    void updateTabanca(TabancaModel tabancaModel);

    @Query("SELECT * FROM tabanca")
    List<TabancaModel> getAll();

    @Query("SELECT * FROM tabanca WHERE tabanca_id = :id")
    TabancaModel getById(int id);

    @Query("SELECT * FROM tabanca WHERE dist_id = :distritoId")
    List<TabancaModel> getByDistrito(int distritoId);

    @Query("SELECT * FROM tabanca WHERE isSynced = 0")
    List<TabancaModel> getUnsyncedTabanca();

    @Query("UPDATE tabanca SET isSynced = 1, serverId = :serverId WHERE tabanca_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM tabanca WHERE serverId = :serverId")
    TabancaModel getByServerId(String serverId);
}