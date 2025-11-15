package com.example.sirep.Model;

public class GestaoEleicaoModel {
    private int cardIcon;
    private String cardTitulo, cardDescricao;

    public GestaoEleicaoModel(int icon, String titulo, String descricao){
        this.cardIcon = icon;
        this.cardTitulo = titulo;
        this.cardDescricao = descricao;
    }

    public int getCardIcon() {
        return cardIcon;
    }

    public void setCardIcon(int cardIcon) {
        this.cardIcon = cardIcon;
    }

    public String getCardTitulo() {
        return cardTitulo;
    }

    public void setCardTitulo(String cardTitulo) {
        this.cardTitulo = cardTitulo;
    }

    public String getCardDescricao() {
        return cardDescricao;
    }

    public void setCardDescricao(String cardDescricao) {
        this.cardDescricao = cardDescricao;
    }
}
