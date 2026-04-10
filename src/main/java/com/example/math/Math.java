package com.example.math;

public class Math {
    public static boolean isNumber(String string) {
        if (string == null) return false;
        try {
            Float.parseFloat(string);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
