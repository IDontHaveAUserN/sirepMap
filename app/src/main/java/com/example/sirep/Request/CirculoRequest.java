package com.example.sirep.Request;

public class CirculoRequest {
    public int reg_id;
    public String cir_numero;
    public double cir_nb_deputado;

    public CirculoRequest(int reg_id, String cir_numero, double cir_nb_deputado) {
        this.reg_id = reg_id;
        this.cir_numero = cir_numero;
        this.cir_nb_deputado = cir_nb_deputado;
    }
}
