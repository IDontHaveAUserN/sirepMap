package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "regiao")
public class RegiaoModel {
    @PrimaryKey(autoGenerate = true)
    public int reg_id;
    public String reg_code_iso;
    public String reg_capital;
    public String reg_tipo;
    public String reg_designacao;
    public boolean isSynced = false;
    public String serverId;
    public RegiaoModel() {}
}
