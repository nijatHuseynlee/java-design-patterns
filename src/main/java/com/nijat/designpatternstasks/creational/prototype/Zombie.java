package com.nijat.designpatternstasks.creational.prototype;

public class Zombie extends Enemy {
    private ZombieVariant variant;

    @Override
    protected Zombie clone() throws CloneNotSupportedException {
        return (Zombie) super.clone();
    }

    public ZombieVariant getVariant() {
        return variant;
    }

    public void setVariant(ZombieVariant variant) {
        this.variant = variant;
    }
}
