package com.carematrix.backend.utils;

import com.carematrix.backend.entity.VitalStatus;

public class StatusMapper {

    public static String getStatusEmoji(VitalStatus status) {
        if (status == null) return "N/A";
        return switch (status) {
            case CRITICAL -> "CRITICAL 🔴";
            case WARNING  -> "WARNING 🟡";
            case NORMAL   -> "NORMAL 🟢";
        };
    }
}
