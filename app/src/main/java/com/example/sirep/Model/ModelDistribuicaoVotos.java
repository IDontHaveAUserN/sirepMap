package com.example.sirep.Model;

public class ModelDistribuicaoVotos {
    private int avatar;
    private int position;
    private String name;

    public ModelDistribuicaoVotos(int position, int avatar, String name) {
        this.avatar = avatar;
        this.position = position;
        this.name = name;
    }

    public int getAvatar() {
        return avatar;
    }

    public void setAvatar(int avatar) {
        this.avatar = avatar;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
