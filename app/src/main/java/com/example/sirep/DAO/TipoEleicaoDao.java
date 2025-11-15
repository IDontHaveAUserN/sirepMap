package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sirep.Model.TipoEleicaoModel;

import java.util.List;

@Dao
public interface TipoEleicaoDao {
    @Insert
    long insert(TipoEleicaoModel tipoEleicao);

    @Update
    void updateTipoEleicao(TipoEleicaoModel tipoEleicaoModel);

    @Query("SELECT * FROM tipoeleicao")
    List<TipoEleicaoModel> getAll();

    @Query("SELECT * FROM tipoeleicao WHERE isSynced = 0")
    List<TipoEleicaoModel> getUnsyncedUsers();

    @Query("UPDATE tipoeleicao SET isSynced = 1, serverId = :serverId WHERE tipele_id = :localId")
    void markAsSynced(int localId, String serverId);

    @Query("SELECT * FROM tipoeleicao WHERE serverId = :serverId")
    TipoEleicaoModel getByServerId(String serverId);
}
