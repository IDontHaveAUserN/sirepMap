package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "setor",
        foreignKeys = @ForeignKey(
                entity = CirculoModel.class,
                parentColumns = "cir_id",
                childColumns = "cir_id",
                onDelete = ForeignKey.CASCADE
        )
)
public class SetorModel {
    @PrimaryKey(autoGenerate = true)
    public int set_id;
    public int cir_id;
    public String set_nome;
    public boolean isSynced = false;
    public String serverId;
    public SetorModel() {}
}
