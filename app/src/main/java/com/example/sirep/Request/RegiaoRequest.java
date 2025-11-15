package com.example.sirep.Request;

public class RegiaoRequest {
    public String reg_code_iso;
    public String reg_capital;
    public String reg_tipo;
    public String reg_designacao;

    public RegiaoRequest(String reg_code_iso, String reg_capital, String reg_tipo, String reg_designacao) {
        this.reg_code_iso = reg_code_iso;
        this.reg_capital = reg_capital;
        this.reg_tipo = reg_tipo;
        this.reg_designacao = reg_designacao;
    }
}
