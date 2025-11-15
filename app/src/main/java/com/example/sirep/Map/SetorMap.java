package com.example.sirep.Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SetorMap {
    Map<String, List<String>> setoresPorCirculo = new HashMap<String, List<String>>() {{
        put("Circulo 1", Arrays.asList("Catió", "Komo"));
        put("Circulo 2", Arrays.asList("Bedanda", "Cacine", "Quebo"));
        put("Circulo 3", Arrays.asList("Buba", "Empada"));
        put("Circulo 4", Arrays.asList("Fulacunda", "Tite"));
        put("Circulo 5", Arrays.asList("Bissorã"));
        put("Circulo 6", Arrays.asList("Farim"));
        put("Circulo 7", Arrays.asList("Mansaba"));
        put("Circulo 8", Arrays.asList("Mansoa", "Nhacra"));
        put("Circulo 9", Arrays.asList("Quinhamel", "Ondame"));
        put("Circulo 10", Arrays.asList("Safim", "Prabis"));
        put("Circulo 11", Arrays.asList("Bolama", "Bubaque", "Caravela", "Uno"));
        put("Circulo 12", Arrays.asList("Bafatá", "Cossé"));
        put("Circulo 13", Arrays.asList("Banbadinca", "Xitole"));
        put("Circulo 14", Arrays.asList("Cuntubuel", "Ganadú"));
        put("Circulo 15", Arrays.asList("Boe", "Pitche"));
        put("Circulo 16", Arrays.asList("Gabu"));
        put("Circulo 17", Arrays.asList("Pirada"));
        put("Circulo 18", Arrays.asList("Sonaco"));
        put("Circulo 19", Arrays.asList("Ingoré", "Bigene", "Bula"));
        put("Circulo 20", Arrays.asList("Caio", "Canchungo"));
        put("Circulo 21", Arrays.asList("Cacheu", "Calequisse", "São Domingos"));
        put("Circulo 22", Arrays.asList("Senegal-Dakar", "Gambia", "Guine-Conacry", "Cabo Verde", "Senegal-Ziguinchor", "Mauritania"));
        put("Circulo 23", Arrays.asList("Portugal", "Espanha", "França", "Italia", "Inglaterra", "Alemanhã", "Benelux"));
        put("Circulo 24", Arrays.asList("C. E. Nº 24"));
        put("Circulo 25", Arrays.asList("C. E. No 25"));
        put("Circulo 26", Arrays.asList("C. E. No 26"));
        put("Circulo 27", Arrays.asList("C. E. No 27"));
        put("Circulo 28", Arrays.asList("C. E. No 28"));
        put("Circulo 29", Arrays.asList("C. E. No 29"));
    }};

    public List<String> getSetores(String circulo) {
        return setoresPorCirculo.get(circulo);
    }

    public boolean isValidSetor(String circulo, String setor) {
        List<String> setores = setoresPorCirculo.get(circulo);
        return setores != null && setores.contains(setor);
    }
}
