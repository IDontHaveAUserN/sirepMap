package com.example.sirep.Response;

import java.util.List;

public class MesaAPIResponse {
    public String estatuto;
    public String mensagem;
    public List<MesaData> data;

    public static class MesaData {
        public int mesa_id;
        public int tabanca_id;
        public String mesa_numero;
        public int mesa_nb_inscrito;
    }
}