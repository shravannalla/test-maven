package io.github.shravannalla.utils;

public class StringUtils {

    public static String capitalize(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.substring(0, 1).toUpperCase() + input.substring(1);
    }

    public static String repeat(String input, int times) {
        return input.repeat(Math.max(0, times));
    }
}
