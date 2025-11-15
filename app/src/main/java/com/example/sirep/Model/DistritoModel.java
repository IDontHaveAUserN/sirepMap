package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "distrito",
        foreignKeys = @ForeignKey(
                entity = SetorModel.class,
                parentColumns = "set_id",
                childColumns = "set_id",
                onDelete = ForeignKey.CASCADE
        )
)
public class DistritoModel {
    @PrimaryKey(autoGenerate = true)
    public int dist_id;

    public int set_id;

    public String dist_numero;
    public boolean isSynced = false;
    public String serverId;

    public DistritoModel() {}
}
