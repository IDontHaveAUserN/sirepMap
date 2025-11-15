package com.example.sirep.Map;

import java.util.HashMap;
import java.util.Map;

public class CEN24MesaMapping {
    private static final Map<String, Integer> MESA_ID_MAPPING = new HashMap<String, Integer>() {{
        // C.E. Nº 24 Mesas with mesa_id
        put("Rossio/Casa de Rogerio Costa_1", 3102);
        put("Rossio/Gã Baticã_2", 3103);
        put("Rossio/Casa Asba Mbali_1", 3104);
        put("Rossio/Casa de Lassana Wague_2", 3105);
        put("Caliquir/Jardim Palmeirinha_1", 3106);
        put("Caliquir/Jardim Palmeirinha_2", 3107);
        put("Caliquir/Discoteca Rincon_1", 3108);
        put("Caliquir/Casa de Fatumata Ly_2", 3109);
        put("Caliquir/Casa de Pedro Mendes_1", 3110);
        put("Caliquir/Casa de Pedro Mendes_2", 3111);
        put("Caliquir/Gã Sanha_1", 3112);
        put("Caliquir/Gã Sanha_2", 3113);
        put("Cupilum de Baixa/Armazem Frente Mercado de Sta. Luzia_1", 3114);
        put("Cupilum de Baixa/Armazem Frente Mercado de Sta. Luzia_2", 3115);
        put("Cupilum de Cima/Casa de Miguelinho Nsimba_1", 3116);
        put("Cupilum de Cima/Escola Cheguevara_1", 3117);
        put("Cupilum de Cima/Escola Cheguevara_2", 3118);
        put("Cupilum de Baixa/Escola de Gã Sampaio_1", 3119);
        put("Cupilum de Baixa/Casa de Mamudo Djabi_1", 3120);
        put("Cupilum de Baixo/Capela (Casa da Rosa)_1", 3121);
        put("Cupilum de Baixo/Capela (Casa da Rosa)_2", 3122);
        put("Cupilum de Cima/Casa de Miguel Barbosa_1", 3123);
        put("Cupilum de Cima/Casa de Miguel Barbosa_2", 3124);
        put("Cupilum de Cima/Sede de AJOFAC_1", 3125);
        put("Cupilum de Cima/Casa de Tuncan Cassama_2", 3126);
        put("Cupilum de Cima/Casa de Viriato Cassama_1", 3127);
        put("Cupilum de Baixa/Casa de Augusto Maninho_1", 3128);
        put("Cupilum de Baixa/Sede de AJOCUB_1", 3129);
        put("Cupilum de Baixa/Atras do Ministerio de Saúde_1", 3130);
        put("Cupilum de Cima/Bar Azedinha_1", 3131);
        put("Cupilum de Cima/Bar Azedinha_2", 3132);
        put("Praça / Bairro Setembro/Ao Lado da Casa de Meteus Sanha_1", 3133);
        put("Praça / Bairro Setembro/Casa de Manfode Mane_2", 3134);
        put("Praça / Bairro Setembro/Jardim Titina Sila_1", 3135);
        put("Praça / Bairro Setembro/Jardim Titina Sila_2", 3136);
        put("Praça / Bairro Setembro/UDIB_1", 3137);
        put("Praça / Bairro Setembro/UDIB_2", 3138);
        put("Tchada/Jardim Teresa Badinca_1", 3139);
        put("Tchada/Jardim Teresa Badinca_2", 3140);
        put("Tchada/Casa de Jorge Malu_1", 3141);
        put("Praça / Bairro Setembro/Ao Lado de Direcção Geral de Viação_1", 3142);
        put("Praça / Bairro Setembro/Ao Lado de Direcção Geral de Viação_2", 3143);
        put("Praça / Bairro Setembro/Ao Lado de Direcção Geral de Viação_3", 3144);
        put("Praça / Bairro Setembro/Escola 19 de Setembro_1", 3145);
        put("Praça / Bairro Setembro/Escola 19 de Setembro_2", 3146);
        put("Praça / Bairro Setembro/Escola 19 de Setembro_3", 3147);
        put("Praça / Bairro Setembro/Ao Lado da Padaria Cacheu_1", 3148);
        put("Chão de Papel/Ao Lado da Embaxada Libia_1", 3149);
        put("Chão de Papel/Ao Lado da Embaxada Libia_2", 3150);
        put("Chão de Papel/Escola Patrice Lumumba_1", 3151);
        put("Chão de Papel/Escola Patrice Lumumba_2", 3152);
        put("Chão de Papel/Casa de Maria Nicolacia Lopes_1", 3153);
        put("Varela/Bar Djiu de Mancebo_1", 3154);
        put("Varela/Casa de Antonio Có_2", 3155);
        put("Varela/Casa de Durão de Barros_1", 3156);
        put("Varela/Campo Forçado Debaixo da Mangueira_1", 3157);
        put("Varela/Campo Forçado Debaixo da Mangueira_2", 3158);
        put("Varela/Capela de Varela_1", 3159);
        put("Varela/Capela de Varela_2", 3160);
        put("Chão de Papel/Casa de Adelino Marques Vieira_1", 3161);
        put("Chão de Papel/Casa de Luisa da Costa_1", 3162);
        put("Chão de Papel/Casa de Luisa da Costa_2", 3163);
        put("Chão de Papel/Escola Amizade Guine - Bissau Suecia (Pere)_1", 3164);
        put("Chão de Papel/Casa de João das Neves_1", 3165);
        put("Chão de Papel/Casa de João das Neves_2", 3166);
        put("Chão de Papel/Casa de João das Neves_3", 3167);
        put("Chão de Papel/Casa de João das Neves_4", 3168);
        put("Ilheu dos Rei/Escola do Ilheu do Rei_1", 3169);
    }};

    public static int getMesaId(String tabancaNome, String mesaTexto) {
        // Extract mesa number from "Mesa 1", "Mesa 2", etc.
        String mesaNumero = mesaTexto.replace("Mesa ", "").trim();
        String key = tabancaNome + "_" + mesaNumero;
        return MESA_ID_MAPPING.getOrDefault(key, -1);
    }

    public static boolean isValidMesa(String tabancaNome, String mesaTexto) {
        String mesaNumero = mesaTexto.replace("Mesa ", "").trim();
        String key = tabancaNome + "_" + mesaNumero;
        return MESA_ID_MAPPING.containsKey(key);
    }
}