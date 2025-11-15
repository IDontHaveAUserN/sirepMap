package com.example.sirep.Request;

public class MesaRequest {
    public int tabanca_id;
    public String mesa_numero;
    public double mesa_nb_inscrito;
    public boolean isSynced;
    public String serverId;

    public MesaRequest(String serverId, boolean isSynced, double mesa_nb_inscrito, String mesa_numero, int tabanca_id) {
        this.serverId = serverId;
        this.isSynced = isSynced;
        this.mesa_nb_inscrito = mesa_nb_inscrito;
        this.mesa_numero = mesa_numero;
        this.tabanca_id = tabanca_id;
    }
}
