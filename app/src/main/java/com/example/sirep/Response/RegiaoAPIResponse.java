package com.example.sirep.Response;

public class RegiaoAPIResponse {
    public String estatuto;
    public String mensagem;
    public RegiaoData[] data;

    public static class RegiaoData {
        public int reg_id;
        public String reg_code_iso;
        public String reg_capital;
        public String reg_tipo;
        public String reg_designacao;
    }
}
