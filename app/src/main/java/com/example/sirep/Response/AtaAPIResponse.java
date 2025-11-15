package com.example.sirep.Response;

import java.util.List;

public class AtaAPIResponse {
        public String estatuto;
        public String mensagem;
        public int ata_id;

        public static class AtaData {
            public int ata_id;
            public int mesa_id;
            public String ata_tipo;
        }
}
