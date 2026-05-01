package com.nijat.designpatternstasks.creational.abstractFactory;

public class LightComponentFactory implements ComponentFactory {
    @Override
    public Component createButton() {
        return new LightButton();
    }

    @Override
    public Component createCheckbox() {
        return new LightCheckbox();
    }

    @Override
    public Component createTextField() {
        return new LightTextField();
    }
}
