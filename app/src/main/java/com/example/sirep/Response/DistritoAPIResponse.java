package com.example.sirep.Response;

public class DistritoAPIResponse {
    public String estatuto;
    public String mensagem;
    public DistritoData[] data;

    public static class DistritoData {
        public int dist_id;
        public int set_id;
        public String dist_numero;

    }
}
