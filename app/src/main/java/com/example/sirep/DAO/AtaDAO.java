package com.example.sirep.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.sirep.Model.AtaModel;

import java.util.List;

@Dao
public interface AtaDAO {
    @Insert
    long inserir(AtaModel ataModel);

    @Query("SELECT * FROM ata WHERE mesa_id = :mesaId")
    AtaModel obterPorMesa(int mesaId);

    @Query("SELECT * FROM ata")
    List<AtaModel> obterTodas();

    @Query("UPDATE ata SET isSynced = 1, serverId = :serverId WHERE ata_id = :ataId")
    void marcarComoSincronizado(int ataId, String serverId);

    @Query("DELETE FROM ata WHERE ata_id = :ataId")
    void deletar(int ataId);
}