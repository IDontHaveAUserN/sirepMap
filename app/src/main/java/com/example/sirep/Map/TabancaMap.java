package com.example.sirep.Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TabancaMap {
    Map<String, List<String>> tabancasPorDistrito = new HashMap<String, List<String>>() {{
        // For C. E. Nº 24 districts - Complete mapping based on my database
        put("1", Arrays.asList("Rossio/Casa de Rogerio Costa"));
        put("2", Arrays.asList("Rossio/Gã Baticã"));
        put("3", Arrays.asList("Rossio/Casa Asba Mbali"));
        put("4", Arrays.asList("Rossio/Casa de Lassana Wague"));
        put("5", Arrays.asList("Caliquir/Jardim Palmeirinha"));
        put("6", Arrays.asList("Caliquir/Discoteca Rincon"));
        put("7", Arrays.asList("Caliquir/Casa de Fatumata Ly"));
        put("8", Arrays.asList("Caliquir/Casa de Pedro Mendes"));
        put("9", Arrays.asList("Caliquir/Gã Sanha"));
        put("10", Arrays.asList("Cupilum de Baixa/Armazem Frente Mercado de Sta. Luzia"));
        put("11", Arrays.asList("Cupilum de Cima/Casa de Miguelinho Nsimba"));
        put("12", Arrays.asList("Cupilum de Cima/Escola Cheguevara"));
        put("13", Arrays.asList("Cupilum de Baixa/Escola de Gã Sampaio"));
        put("14", Arrays.asList("Cupilum de Baixa/Casa de Mamudo Djabi"));
        put("15", Arrays.asList("Cupilum de Baixo/Capela (Casa da Rosa)"));
        put("16", Arrays.asList("Cupilum de Cima/Casa de Miguel Barbosa"));
        put("17", Arrays.asList("Cupilum de Cima/Sede de AJOFAC", "Cupilum de Cima/Casa de Tuncan Cassama"));
        put("18", Arrays.asList("Cupilum de Cima/Casa de Viriato Cassama"));
        put("19", Arrays.asList("Cupilum de Baixa/Casa de Augusto Maninho"));
        put("20", Arrays.asList("Cupilum de Baixa/Sede de AJOCUB"));
        put("21", Arrays.asList("Cupilum de Baixa/Atras do Ministerio de Saúde"));
        put("22", Arrays.asList("Cupilum de Cima/Bar Azedinha"));
        put("23", Arrays.asList("Praça / Bairro Setembro/Ao Lado da Casa de Meteus Sanha", "Praça / Bairro Setembro/Casa de Manfode Mane"));
        put("24", Arrays.asList("Praça / Bairro Setembro/Jardim Titina Sila"));
        put("25", Arrays.asList("Praça / Bairro Setembro/UDIB"));
        put("26", Arrays.asList("Tchada/Jardim Teresa Badinca"));
        put("27", Arrays.asList("Tchada/Casa de Jorge Malu"));
        put("28", Arrays.asList("Praça / Bairro Setembro/Ao Lado de Direcção Geral de Viação"));
        put("29", Arrays.asList("Praça / Bairro Setembro/Escola 19 de Setembro"));
        put("30", Arrays.asList("Praça / Bairro Setembro/Ao Lado da Padaria Cacheu"));
        put("31", Arrays.asList("Chão de Papel/Ao Lado da Embaxada Libia"));
        put("32", Arrays.asList("Chão de Papel/Escola Patrice Lumumba"));
        put("33", Arrays.asList("Chão de Papel/Casa de Maria Nicolacia Lopes"));
        put("34", Arrays.asList("Varela/Bar Djiu de Mancebo", "Varela/Casa de Antonio Có"));
        put("35", Arrays.asList("Varela/Casa de Durão de Barros"));
        put("36", Arrays.asList("Varela/Campo Forçado Debaixo da Mangueira"));
        put("37", Arrays.asList("Varela/Capela de Varela"));
        put("38", Arrays.asList("Chão de Papel/Casa de Adelino Marques Vieira"));
        put("39", Arrays.asList("Chão de Papel/Casa de Luisa da Costa"));
        put("40", Arrays.asList("Chão de Papel/Escola Amizade Guine - Bissau Suecia (Pere)"));
        put("41", Arrays.asList("Chão de Papel/Casa de João das Neves"));
        put("42", Arrays.asList("Ilheu dos Rei/Escola do Ilheu do Rei"));

        // Antula districts (127-203)
        put("127", Arrays.asList("Antula/Casa de Augusto Djambacus", "Antula/Casa de Albano F. P. Imbare"));
        put("128", Arrays.asList("Antula/Casa de Carlitos (Feira de Djugudé)"));
        put("129", Arrays.asList("Antula/Casa de António Gomes Correia"));
        put("130", Arrays.asList("Antula/Casa de Nando Cá"));
        put("131", Arrays.asList("Antula/Casa de Armando Bitande Cumba", "Antula/Casa de Nadiatu Djassi",
                "Antula/Casa de Rosa Mendes", "Antula/Casa de Califo Baldé",
                "Antula/Casa de Rofino Nanque", "Antula/Casa de Carlitos Clode"));
        put("132", Arrays.asList("Antula/Casa de Agostinho Lopes", "Antula/Predio de Antigo Combatente"));
        put("133", Arrays.asList("Antula/Baloba de N´dafa", "Antula/Radio Voz de Antula"));
        put("134", Arrays.asList("Antula/Casa de Inacia da Silva", "Antula/Casa de Hilario Indi"));
        put("135", Arrays.asList("Antula/Casa de Domingos Manga"));
        put("136", Arrays.asList("Antula/Casa de Damna Biague"));
        put("137", Arrays.asList("Antula/Casa de Aladje Rachide"));
        put("138", Arrays.asList("Antula/Casa de Pedro Correia"));
        put("139", Arrays.asList("Antula/Casa de Tibna Tchuda"));
        put("140", Arrays.asList("Antula/Casa de João Biambe"));
        put("141", Arrays.asList("Antula/Casa de Sumba Indi"));
        put("142", Arrays.asList("Antula/Casa de Jose Lopes Bedan"));
        put("143", Arrays.asList("Antula/Ao Lado de Bar Nhepeti"));
        put("144", Arrays.asList("Antula/Escola São Francisco de Assis", "Antula/Ao Lado de E. S F. Assis Casa de Midana Sa"));
        put("145", Arrays.asList("Antula/Casa de Albino Ca ( Centro de Saúde)"));
        put("146", Arrays.asList("Antula/Casa de Alberto Mane"));
        put("147", Arrays.asList("Antula/Casa de Má (ao lado de N´bondera)"));
        put("148", Arrays.asList("Antula/Casa de Julio"));
        put("149", Arrays.asList("Antula/Escola Misercórdia"));
        put("150", Arrays.asList("Antula/Atras da Igreja Evangelica", "Antula/Casa de Constantino V. Cabi"));
        put("151", Arrays.asList("Antula/Casa de Marcelino Nanque", "Antula/Casa de Pala"));
        put("152", Arrays.asList("Antula/Casa de Lino Correia( Frente Igreja Evangelica)"));
        put("153", Arrays.asList("Empantcha/Casa de Leola", "Empantcha/Casa de Zeca N´pal"));
        put("154", Arrays.asList("Empantcha/Casa de Mario Quintino N´sila"));
        put("155", Arrays.asList("Empantcha/Casa de Zé Luis"));
        put("156", Arrays.asList("Empantcha/Poilão de Ferradia"));
        put("157", Arrays.asList("Empantcha/Casa de Rui Crabé"));
        put("158", Arrays.asList("Lala Quema/Atrás de Casa de Biague"));
        put("159", Arrays.asList("Antula/Casa de Ansu Camara"));
        put("160", Arrays.asList("Lala Quema/Casa de Magno Aliu Biague"));
        put("161", Arrays.asList("Lala Quema/Escola Guerra Mendes"));
        put("162", Arrays.asList("Lala Quema/Casa de Djamboi Djalo (Escola)"));
        put("163", Arrays.asList("Antula/Escola de Isso"));
        put("164", Arrays.asList("Antula/OZEPI"));
        put("165", Arrays.asList("Pluba de Baixo/Casa de Serifo Camara (Contentor Verde)"));
        put("166", Arrays.asList("Pluba de Baixo/Casa de Mateus Yala (Tres Poilões)"));
        put("167", Arrays.asList("Pluba de Cima/Feira de cabaceira"));
        put("168", Arrays.asList("Lala Quema/Casa de Sabinho Sanha (ao Lado de campo)"));
        put("169", Arrays.asList("Lala Quema/Antena de Orange"));
        put("170", Arrays.asList("Lala Quema/Bar Bombolom"));
        put("171", Arrays.asList("Empantcha/Casa de Alberto Tchongo"));
        put("172", Arrays.asList("Empantcha/Casa de Raul Fernandes"));
        put("173", Arrays.asList("Empantcha/Casa de Braima Mané", "Empantcha/Casa de Saba"));
        put("174", Arrays.asList("Empantcha/Casa de Agostinho"));
        put("175", Arrays.asList("Luanda/Casa de Fernando Biague", "Luanda/Casa de Duarte Nhaga (Dunha)"));
        put("176", Arrays.asList("Luanda/Casa de Julia Augusta"));
        put("177", Arrays.asList("Luanda/Atrás de Bar Wede N´quindé", "Luanda/Bar Wede N´quinde"));
        put("178", Arrays.asList("Luanda/Casa de Pedro Pereira", "Luanda/Casa de Suleimane indjai"));
        put("179", Arrays.asList("Luanda/Casa Pascoal Miranda", "Luanda/Casa de Rafael M. M. Maio"));
        put("180", Arrays.asList("Luanda/Mango Verde"));
        put("181", Arrays.asList("Luanda/Escola Godofredo"));
        put("182", Arrays.asList("QG/Bar Floresta"));
        put("183", Arrays.asList("Massa Cobra/Casa de Mario Soares"));
        put("184", Arrays.asList("Pluba de Cima/Casa de Mariama Só"));
        put("185", Arrays.asList("Pluba de Cima/Casa de Bitchofla na Fafé"));
        put("186", Arrays.asList("Pluba de Baixo/Casa de Mamadu Aliu Baldé"));
        put("187", Arrays.asList("Pluba de Baixo/Casa de Malam Cissé (Tribunal)"));
        put("188", Arrays.asList("Pluba de Cima/Atras da casa de Lino Leal"));
        put("189", Arrays.asList("São Vicente Paulo/Escola 1 de Maio"));
        put("190", Arrays.asList("São Vicente Paulo/Bar Bistro"));
        put("191", Arrays.asList("Pluba de Cima/Direcção Geral de Ambiente"));
        put("192", Arrays.asList("Flefé/Pensão João Cubala", "Flefé/"));
        put("193", Arrays.asList("Flefé/Antigo Casa de Abel Incada"));
        put("194", Arrays.asList("Flefé/Casa de Carmen Perreira"));
        put("195", Arrays.asList("Santa Luzia/Casa de Misericórdia"));
        put("196", Arrays.asList("Santa Luzia/Escola de Santa Luzia"));
        put("197", Arrays.asList("Santa Luzia/Casa de Carmem Pereira", "Santa Luzia/Casa de Tete"));
        put("198", Arrays.asList("Cadjila/Casa de Regulo"));
        put("199", Arrays.asList("Santa Luzia/Antigo Bar Lisboa"));
        put("200", Arrays.asList("Luanda/Casa de Mutaro", "Luanda/Casa de Victor Martins"));
        put("201", Arrays.asList("Luanda/Casa de Aula Sadja"));
        put("202", Arrays.asList("Antula (Pabidjar)/Casa de Americano"));
        put("203", Arrays.asList("Antula (Ondame)/Escola Nghala Abeni", "Antula (Ondame)/Casa de Manu"));

        // Add mappings for other districts from my database...

        // For districts without specific tabancas, provide generic ones
        put("43", Arrays.asList("Buba Centro", "Buba Nova", "Buba Porto"));
        put("44", Arrays.asList("Buba Leste", "Buba Oeste"));
        put("45", Arrays.asList("Buba Sul", "Buba Norte"));

        put("46", Arrays.asList("Empada Centro", "Empada de Baixo"));
        put("47", Arrays.asList("Empada Norte", "Empada Sul"));
        put("48", Arrays.asList("Empada Leste", "Empada Oeste"));
        put("49", Arrays.asList("Empada Velha", "Empada Nova"));
        put("50", Arrays.asList("Empada Central", "Empada Peripheral"));
        put("51", Arrays.asList("Empada Rural", "Empada Urbana"));

        put("52", Arrays.asList("Fulacunda Centro", "Fulacunda Sul"));
        put("53", Arrays.asList("Fulacunda Norte", "Fulacunda Leste"));
        put("54", Arrays.asList("Fulacunda Oeste", "Fulacunda Central"));
        put("55", Arrays.asList("Fulacunda Velha", "Fulacunda Nova"));
        put("56", Arrays.asList("Fulacunda Rural", "Fulacunda Urbana"));
        put("57", Arrays.asList("Fulacunda Principal", "Fulacunda Secundaria"));
        put("58", Arrays.asList("Fulacunda A", "Fulacunda B"));
        put("59", Arrays.asList("Fulacunda C", "Fulacunda D"));
        put("62", Arrays.asList("Fulacunda E", "Fulacunda F"));

        put("60", Arrays.asList("Tite Centro", "Tite Porto", "Tite Norte"));
        put("61", Arrays.asList("Tite Sul", "Tite Leste"));
        put("62", Arrays.asList("Tite Oeste", "Tite Central"));
        put("63", Arrays.asList("Tite Velho", "Tite Novo"));
        put("64", Arrays.asList("Tite Principal", "Tite Secundario"));
        put("65", Arrays.asList("Tite A", "Tite B"));
        put("66", Arrays.asList("Tite C", "Tite D"));
        put("67", Arrays.asList("Tite E", "Tite F"));
        put("68", Arrays.asList("Tite G", "Tite H"));
        put("69", Arrays.asList("Tite I", "Tite J"));
        put("70", Arrays.asList("Tite K", "Tite L"));

        put("71", Arrays.asList("Bissorã Centro", "Bissorã Fula", "Bissorã Mandinga"));
        put("72", Arrays.asList("Bissorã Norte", "Bissorã Sul"));
        put("73", Arrays.asList("Bissorã Leste", "Bissorã Oeste"));
        put("74", Arrays.asList("Bissorã Velho", "Bissorã Novo"));
        put("75", Arrays.asList("Bissorã Principal", "Bissorã Secundario"));
        put("76", Arrays.asList("Bissorã Rural", "Bissorã Urbano"));

        put("77", Arrays.asList("Farim Centro", "Farim Sona", "Farim Cima"));
        put("78", Arrays.asList("Farim Norte", "Farim Sul"));
        put("79", Arrays.asList("Farim Leste", "Farim Oeste"));
        put("80", Arrays.asList("Farim Velho", "Farim Novo"));
        put("81", Arrays.asList("Farim Principal", "Farim Secundario"));
        put("82", Arrays.asList("Farim A", "Farim B"));
        put("83", Arrays.asList("Farim C", "Farim D"));
        put("84", Arrays.asList("Farim E", "Farim F"));
        put("85", Arrays.asList("Farim G", "Farim H"));
        put("86", Arrays.asList("Farim I", "Farim J"));
        put("87", Arrays.asList("Farim K", "Farim L"));

        // Add more generic mappings for other districts as needed...

        // For international setores
        put("Senegal-Dakar_1", Arrays.asList("Dakar Centro", "Dakar Norte", "Dakar Sul"));
        put("Senegal-Dakar_2", Arrays.asList("Dakar Leste", "Dakar Oeste"));
        put("Senegal-Dakar_3", Arrays.asList("Dakar Central", "Dakar Peripheral"));

        put("Gambia_1", Arrays.asList("Gambia Centro", "Gambia Norte", "Gambia Sul"));
        put("Gambia_2", Arrays.asList("Gambia Leste", "Gambia Oeste"));
        put("Gambia_3", Arrays.asList("Gambia Principal", "Gambia Secundario"));

        put("Guine-Conacry_1", Arrays.asList("Conacry Centro", "Conacry Leste", "Conacry Oeste"));
        put("Guine-Conacry_2", Arrays.asList("Conacry Norte", "Conacry Sul"));
        put("Guine-Conacry_3", Arrays.asList("Conacry Principal", "Conacry Secundario"));

        put("Cabo Verde_1", Arrays.asList("Praia Centro", "Mindelo", "Sal"));
        put("Cabo Verde_2", Arrays.asList("Santiago", "Santo Antão"));
        put("Cabo Verde_3", Arrays.asList("São Vicente", "Fogo"));

        // For other Círculos Especiais
        put("C. E. Nº 25_1", Arrays.asList("Tabanca 1", "Tabanca 2"));
        put("C. E. Nº 25_2", Arrays.asList("Tabanca 3", "Tabanca 4"));
        put("C. E. Nº 25_3", Arrays.asList("Tabanca 5", "Tabanca 6"));

        put("C. E. Nº 26_1", Arrays.asList("Tabanca A", "Tabanca B"));
        put("C. E. Nº 26_2", Arrays.asList("Tabanca C", "Tabanca D"));
        put("C. E. Nº 26_3", Arrays.asList("Tabanca E", "Tabanca F"));

        put("C. E. Nº 27_1", Arrays.asList("Tabanca Norte", "Tabanca Sul"));
        put("C. E. Nº 27_2", Arrays.asList("Tabanca Leste", "Tabanca Oeste"));
        put("C. E. Nº 27_3", Arrays.asList("Tabanca Centro", "Tabanca Peripheral"));

        put("C. E. Nº 28_1", Arrays.asList("Tabanca Principal", "Tabanca Secundaria"));
        put("C. E. Nº 28_2", Arrays.asList("Tabanca Urbana", "Tabanca Rural"));
        put("C. E. Nº 28_3", Arrays.asList("Tabanca Nova", "Tabanca Velha"));

        put("C. E. Nº 29_1", Arrays.asList("Tabanca Alpha", "Tabanca Beta"));
        put("C. E. Nº 29_2", Arrays.asList("Tabanca Gamma", "Tabanca Delta"));
        put("C. E. Nº 29_3", Arrays.asList("Tabanca Epsilon", "Tabanca Zeta"));
    }};

    public List<String> getTabancas(String distritoNumber) {
        return tabancasPorDistrito.get(distritoNumber);
    }

    public boolean isValidTabanca(String distritoNumber, String tabanca) {
        List<String> tabancas = tabancasPorDistrito.get(distritoNumber);
        return tabancas != null && tabancas.contains(tabanca);
    }
}