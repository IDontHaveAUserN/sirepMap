package com.example.sirep.Response;

public class SetorAPIResponse {
    public String estatuto;
    public String mensagem;
    public SetorData[] data;

    public static class SetorData {
        public int set_id;
        public int cir_id;
        public String set_nome;

    }
}
