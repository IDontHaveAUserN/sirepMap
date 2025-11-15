package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "tabanca",
        foreignKeys = @ForeignKey(
                entity = DistritoModel.class,
                parentColumns = "dist_id",
                childColumns = "dist_id",
                onDelete = ForeignKey.CASCADE
        )
)
public class TabancaModel {
    @PrimaryKey(autoGenerate = true)
    public int tabanca_id;

    public int dist_id;

    public String tabanca_nome;
    public boolean isSynced = false;
    public String serverId;

    public TabancaModel() {}
}