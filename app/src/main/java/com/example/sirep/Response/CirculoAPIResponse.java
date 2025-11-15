package com.example.sirep.Response;

public class CirculoAPIResponse {
    public String estatuto;
    public String mensagem;
    public CirculoData[] data;

    public static class CirculoData {
        public int cir_id;
        public int reg_id;
        public String cir_numero;
        public double cir_nb_deputado;
    }
}
