package com.example.sirep.Response;

import androidx.room.TypeConverters;

import com.example.sirep.Enum.EstadoEnum;
import com.example.sirep.Enum.EstadoEnumConverter;

public class TipoEleicaoAPIResponse {
    public String estatuto;
    public String mensagem;
    public TipoEleicaoData[] data;

    public static class TipoEleicaoData {
        public int tipele_id;
        public String tipele_designacao;
        public int tipele_estado;
    }
}
