package com.example.sirep.Enum;

import androidx.room.PrimaryKey;

public enum EstadoEnum {
    VASIO("0"),
    INCOMPLETO("1"),
    COMPLET0("2");

    private final String value;

    EstadoEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static EstadoEnum fromValue(String value) {
        for (EstadoEnum estadoEnum : EstadoEnum.values()) {
            if (estadoEnum.value.equals(value)) {
                return estadoEnum;
            }
        }
        throw new IllegalArgumentException("Valor não conhecido: "+value);
    }
}
