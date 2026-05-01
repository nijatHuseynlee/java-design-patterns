package com.nijat.designpatternstasks.structural.decorator;

public class MainApp {
    public static void main(String[] args) {
        //create Expresso with milk
        Coffee expresso = new Espresso();
        expresso = new MilkDecorator(expresso);

        System.out.println(
               "Order: " + expresso.description()
                + "\nPrice: " + expresso.cost()
        );

        System.out.println();

        //create Decaf with Mocha, Whipped Cream, Mocha, Vanilla
        Coffee decaf = new Decaf();
        decaf = new MochaDecorator(decaf);
        decaf = new WhippedCreamDecorator(decaf);
        decaf = new MochaDecorator(decaf);
        decaf = new VanillaDecorator(decaf);

        System.out.println(
                "Order: " + decaf.description()
                + "\nPrice: " + decaf.cost()
        );
    }
}
