package com.nijat.designpatternstasks.structural.bridge;

import java.util.HashMap;
import java.util.Map;

public class CharacterFactory {
    private static final Map<String, Character> pool = new HashMap<>();

    public static Character getCharacter(char symbol, String font, int size, String color) {
        String key = symbol + font + size + color;

        if(!pool.containsKey(key)) {
            pool.put(key, new CharacterGlyph(symbol, font, size, color));
            System.out.println("Creating character: '" + symbol + "' ["+ font + ", " + size + "pt, " + color + "]");
        } else {
            System.out.println("Creating character: '" + symbol + "' ["+ font + ", " + size + "pt, " + color + "] - REUSING existing");
        }

        return pool.get(key);
    }

    public static int getPoolSize() {
        return pool.size();
    }

    public static void printStatistics(int totalCharacters) {
        int unique = pool.size();
        int saved = totalCharacters - unique;
        double percentage = (saved * 100.0) / totalCharacters;

        System.out.println("\n=== Memory Statistics ===");
        System.out.println("Characters in document: " + totalCharacters);
        System.out.println("Unique character objects: " + unique);
        System.out.println("Memory saved: " + String.format("%.0f%%", percentage)
                + " (" + saved + " objects reused)");
    }
}
