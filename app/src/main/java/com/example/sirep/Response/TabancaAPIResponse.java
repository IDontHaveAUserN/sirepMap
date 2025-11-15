package com.example.sirep.Response;

public class TabancaAPIResponse {
    public String estatuto;
    public String mensagem;
    public TabancaData[] data;

    public static class TabancaData {
        public int tabanca_id;
        public int dist_id;
        public String tabanca_nome;
    }
}