package com.nijat.designpatternstasks.creational.abstractFactory;

public class MainApp {
    public static void main(String[] args) {
        //create light components
        ComponentFactory lightFactory = new LightComponentFactory();

        //render light button
        Component lightButton = lightFactory.createButton();
        lightButton.render();

        //render light checkbox
        Component lightCheckbox = lightFactory.createCheckbox();
        lightCheckbox.render();

        //render light text field
        Component lightTextField = lightFactory.createTextField();
        lightTextField.render();

        System.out.println();


        //create dark components
        ComponentFactory darkFactory = new DarkComponentFactory();

        //render dark button
        Component darkButton = darkFactory.createButton();
        darkButton.render();

        //render dark checkbox
        Component darkCheckbox = darkFactory.createCheckbox();
        darkCheckbox.render();

        //render dark text field
        Component darkTextField = darkFactory.createTextField();
        darkTextField.render();
    }
}
