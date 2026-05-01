package com.nijat.designpatternstasks.structural.flyweight;

public class Particle {
    private final ParticleType type;

    public Particle(ParticleType type) {
        this.type = type;
    }

    public void render(int x, int y, int velocityX, int velocityY) {
        System.out.println("Rendering " + type.getType() + " at (" + x + ", " + y + ") " +
                "velocity (" + velocityX + ", " + velocityY + ") | " +
                "texture=" + type.getTexture() + " color=" + type.getColor() + " size=" + type.getSize());
    }

    public ParticleType getType() {
        return type;
    }
}
