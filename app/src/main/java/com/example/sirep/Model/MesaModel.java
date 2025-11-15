package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "mesa",
        foreignKeys = @ForeignKey(
                entity = TabancaModel.class,
                parentColumns = "tabanca_id",
                childColumns = "tabanca_id",
                onDelete = ForeignKey.CASCADE
        )
)
public class MesaModel {
    @PrimaryKey(autoGenerate = true)
    public int mesa_id;

    public int tabanca_id;

    public String mesa_numero;
    public double mesa_nb_inscrito;
    public boolean isSynced = false;
    public String serverId;

    public MesaModel() {}
}