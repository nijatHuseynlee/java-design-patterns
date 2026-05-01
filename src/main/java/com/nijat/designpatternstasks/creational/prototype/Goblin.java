package com.nijat.designpatternstasks.creational.prototype;

public class Goblin extends Enemy {
    private GoblinVariant variant;

    @Override
    protected Goblin clone() throws CloneNotSupportedException {
        return (Goblin) super.clone();
    }

    public GoblinVariant getVariant() {
        return variant;
    }

    public void setVariant(GoblinVariant variant) {
        this.variant = variant;
    }

}
