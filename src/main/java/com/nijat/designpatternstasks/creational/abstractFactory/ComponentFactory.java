package com.nijat.designpatternstasks.creational.abstractFactory;

public interface ComponentFactory {
    public Component createButton();

    public Component createCheckbox();

    public Component createTextField();
}
