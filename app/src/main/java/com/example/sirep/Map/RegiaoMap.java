package com.example.sirep.Map;

import java.util.Arrays;
import java.util.List;

public class RegiaoMap {
    List<String> regioes = Arrays.asList(
            "Tombali",
            "Quinará",
            "Oio",
            "Biombo",
            "Bolama - Bijagos",
            "Bafatá",
            "Gabu",
            "Cacheu",
            "Africa - Europa",
            "SAB"
    );

    public List<String> getRegiao(){
        return regioes;
    }
    public boolean isValidRegiao(String regiao) {
        return regioes.contains(regiao);
    }
}
