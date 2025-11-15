package com.example.sirep.Request;

import androidx.room.TypeConverters;

import com.example.sirep.Enum.EstadoEnum;
import com.example.sirep.Enum.EstadoEnumConverter;

public class TipoEleicaoRequest {
    public String tipele_designacao;
    @TypeConverters(EstadoEnumConverter.class)
    public EstadoEnum tipele_estado;

    public TipoEleicaoRequest(String tipele_designacao, EstadoEnum tipele_estado) {
        this.tipele_designacao = tipele_designacao;
        this.tipele_estado = tipele_estado;
    }
}
