package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "circulo",
        foreignKeys = @ForeignKey(
                entity = RegiaoModel.class,
                parentColumns = "reg_id",
                childColumns = "reg_id",
                onDelete = ForeignKey.CASCADE
        )
)
public class CirculoModel {
    @PrimaryKey(autoGenerate = true)
    public int cir_id;
    public int reg_id;
    public String cir_numero;
    public double cir_nb_deputado;
    public boolean isSynced = false;
    public String serverId;
    public CirculoModel() {}
}
