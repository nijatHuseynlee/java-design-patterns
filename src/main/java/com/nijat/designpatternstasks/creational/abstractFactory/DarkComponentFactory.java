package com.nijat.designpatternstasks.creational.abstractFactory;

public class DarkComponentFactory implements ComponentFactory {
    @Override
    public Component createButton() {
        return new DarkButton();
    }

    @Override
    public Component createCheckbox() {
        return new DarkCheckbox();
    }

    @Override
    public Component createTextField() {
        return new DarkTextField();
    }
}
