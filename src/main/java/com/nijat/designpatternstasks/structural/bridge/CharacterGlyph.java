package com.nijat.designpatternstasks.structural.bridge;

public class CharacterGlyph implements Character{
    private final char symbol;
    private final String font;
    private final int size;
    private final String color;

    public CharacterGlyph(char symbol, String font, int size, String color) {
        this.symbol = symbol;
        this.font = font;
        this.size = size;
        this.color = color;
    }

    @Override
    public void render(int x, int y) {
        System.out.println("Rendering '" + symbol + "' at (" + x + ", " + y + ") ["+ font + ", " + size + "pt, " + color + "]");
    }
}
