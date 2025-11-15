package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "ata",
        foreignKeys = @ForeignKey(
                entity = MesaModel.class,
                parentColumns = "mesa_id",
                childColumns = "mesa_id",
                onDelete = ForeignKey.CASCADE
        )
)
public class AtaModel {
    @PrimaryKey(autoGenerate = true)
    public int ata_id;

    public int mesa_id;
    public String ata_tipo;
    public int ata_nb_valido;
    public int ata_nb_nulo;
    public int ata_nb_branco;
    public int ata_nb_protesto;
    public int ata_nb_abstencao;
    public int ata_nb_votantes;
    public String ata_estado;
    public boolean isSynced = false;
    public String serverId;

    public AtaModel() {}

    public AtaModel(int mesa_id, String ata_tipo, int ata_nb_valido, int ata_nb_nulo,
                    int ata_nb_branco, int ata_nb_protesto, int ata_nb_abstencao,
                    int ata_nb_votantes, String ata_estado) {
        this.mesa_id = mesa_id;
        this.ata_tipo = ata_tipo;
        this.ata_nb_valido = ata_nb_valido;
        this.ata_nb_nulo = ata_nb_nulo;
        this.ata_nb_branco = ata_nb_branco;
        this.ata_nb_protesto = ata_nb_protesto;
        this.ata_nb_abstencao = ata_nb_abstencao;
        this.ata_nb_votantes = ata_nb_votantes;
        this.ata_estado = ata_estado;
        this.isSynced = true;
        this.serverId = "";
    }
}