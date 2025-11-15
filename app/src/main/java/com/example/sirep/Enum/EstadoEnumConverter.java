package com.example.sirep.Enum;

import androidx.room.TypeConverter;
import androidx.room.TypeConverters;

import com.example.sirep.Enum.EstadoEnum;

public class EstadoEnumConverter {
    @TypeConverter
    public static EstadoEnum fromString(String value) {
        return value == null ? null : EstadoEnum.fromValue(value);
    }

    @TypeConverter
    public static String estadoEnumToString(EstadoEnum estadoEnum) {
        return estadoEnum == null ? null : estadoEnum.getValue();
    }
}