package com.nijat.designpatternstasks.structural.bridge;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Creating Characters for \"Hello World\" ===");
        Character H = CharacterFactory.getCharacter('H', "Arial", 12, "Black");  // Created
        Character e = CharacterFactory.getCharacter('e', "Arial", 12, "Black");  // Created
        Character l = CharacterFactory.getCharacter('l', "Arial", 12, "Black");  // Created
        Character o = CharacterFactory.getCharacter('o', "Arial", 12, "Black");  // Created
        Character space = CharacterFactory.getCharacter(' ', "Arial", 12, "Black");  // Created
        Character W = CharacterFactory.getCharacter('W', "Arial", 12, "Black");  // Created
        Character o2 = CharacterFactory.getCharacter('o', "Arial", 12, "Black");  // REUSED!
        Character r = CharacterFactory.getCharacter('r', "Arial", 12, "Black");  // Created
        Character l2 = CharacterFactory.getCharacter('l', "Arial", 12, "Black");  // REUSED!
        Character d = CharacterFactory.getCharacter('d', "Arial", 12, "Black");  // Created

        System.out.println("=== Rendering \"Hello World\" ===");

        H.render(10, 100);
        e.render(11, 100);
        l.render(12, 100);
        l.render(12, 100);
        o.render(12, 100);
        space.render(13, 100);
        W.render(14, 100);
        o2.render(15, 100);
        r.render(16, 100);
        l2.render(17, 100);
        d.render(18, 100);

        CharacterFactory.printStatistics(11);
    }
}
