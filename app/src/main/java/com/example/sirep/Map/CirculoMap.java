package com.example.sirep.Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CirculoMap {
    Map<String, List<String>> circulosPorRegiao = new HashMap<String, List<String>>() {
        {
            put("Tombali", Arrays.asList("Circulo 1", "Circulo 2"));
            put("Quinará", Arrays.asList("Circulo 3", "Circulo 4"));
            put("Oio", Arrays.asList("Circulo 5", "Circulo 6", "Circulo 7", "Circulo 8"));
            put("Biombo", Arrays.asList("Circulo 9", "Circulo 10"));
            put("Bolama - Bijagos", Arrays.asList("Circulo 11"));
            put("Bafatá", Arrays.asList("Circulo 12", "Circulo 13", "Circulo 14"));
            put("Gabu", Arrays.asList("Circulo 15", "Circulo 16", "Circulo 17", "Circulo 18"));
            put("Cacheu", Arrays.asList("Circulo 19", "Circulo 20", "Circulo 21"));
            put("Africa - Europa", Arrays.asList("Circulo 22", "Circulo 23"));
            put("SAB", Arrays.asList("Circulo 24", "Circulo 25", "Circulo 26", "Circulo 27", "Circulo 28", "Circulo 29"));
        }
    };

    public List<String> getCirculos(String regiao) {
        return circulosPorRegiao.get(regiao);
    }

    public boolean isValidCirculo(String regiao, String circulo) {
        List<String> circulos = circulosPorRegiao.get(regiao);
        return circulos != null && circulos.contains(circulo);
    }
}
