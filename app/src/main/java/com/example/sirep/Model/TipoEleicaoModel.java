package com.example.sirep.Model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.sirep.Enum.EstadoEnum;
import com.example.sirep.Enum.EstadoEnumConverter;

@Entity(tableName = "tipoeleicao")
public class TipoEleicaoModel {
    @PrimaryKey (autoGenerate = true)
    public int tipele_id;
    public String tipele_designacao;
    @TypeConverters(EstadoEnumConverter.class)
    public EstadoEnum tipele_estado;

    public boolean isSynced = false;
    public String serverId;
}
