package com.nijat.designpatternstasks.structural.flyweight;

public class ParticleType {
    private final String type;
    private final String color;
    private final String texture;
    private final int size;

    public ParticleType(String type, String color, String texture, int size) {
        this.type = type;
        this.color = color;
        this.texture = texture;
        this.size = size;
    }

    public String getType() {
        return type;
    }

    public String getColor() {
        return color;
    }

    public String getTexture() {
        return texture;
    }

    public int getSize() {
        return size;
    }
}
