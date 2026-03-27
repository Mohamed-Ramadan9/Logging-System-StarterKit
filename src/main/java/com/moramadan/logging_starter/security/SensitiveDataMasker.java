package com.moramadan.logging_starter.security;

public class SensitiveDataMasker {

    public static String mask(String input) {
        if (input == null) return null;

        return input
                .replaceAll("\"password\":\".*?\"", "\"password\":\"****\"")
                .replaceAll("\"cardNumber\":\".*?\"", "\"cardNumber\":\"****\"");
    }
}