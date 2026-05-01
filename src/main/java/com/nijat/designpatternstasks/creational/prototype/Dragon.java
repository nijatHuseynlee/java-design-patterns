package com.nijat.designpatternstasks.creational.prototype;

public class Dragon extends Enemy {
    private DragonVariant variant;

    @Override
    protected Dragon clone() throws CloneNotSupportedException {
        return (Dragon) super.clone();
    }

    public DragonVariant getVariant() {
        return variant;
    }

    public void setVariant(DragonVariant variant) {
        this.variant = variant;
    }
}
