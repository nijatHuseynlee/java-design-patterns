package com.nijat.designpatternstasks.creational.prototype;

import java.util.ArrayList;
import java.util.Random;

public class MainApp {
    public static void main(String[] args) throws CloneNotSupportedException {
        //generate master enemies
        Goblin masterGoblin = new Goblin();
        System.out.println("Master Goblin Generated");

        Dragon masterDragon = new Dragon();
        System.out.println("Master Dragon Generated");

        Zombie masterZombie = new Zombie();
        System.out.println("Master Zombie Generated");

        //generate goblin clones clones
        Goblin clonedGoblin1 = masterGoblin.clone();
        clonedGoblin1.setVariant(GoblinVariant.SCOUT);
        clonedGoblin1.setPosition(0);
        clonedGoblin1.setDamage(0);
        clonedGoblin1.setHealth(100);

        Goblin clonedGoblin2 = masterGoblin.clone();
        clonedGoblin2.setVariant(GoblinVariant.SCOUT);
        clonedGoblin2.setPosition(10);
        clonedGoblin2.setDamage(0);
        clonedGoblin2.setHealth(90);

        System.out.println("Checking clones are independent: " + (clonedGoblin1.getPosition() != clonedGoblin2.getPosition()));

        System.out.println();

        //clone masterDragon 10 times with random version
        ArrayList<Dragon> dragonList = new ArrayList<Dragon>();
        for (int i = 0; i < 10; i ++) {
            Dragon dragon = masterDragon.clone();
            dragon.setVariant(DragonVariant.values()[new Random().nextInt(DragonVariant.values().length)]);
            dragon.setPosition(new Random().nextInt(100));
            dragon.setDamage(new Random().nextInt(50));
            dragon.setHealth(new Random().nextInt(100));
            dragonList.add(dragon);
        }
        System.out.println("Generated 10 dragon clones fastly");

        System.out.println();

        //clone masterZombie 100 times with random version
        ArrayList<Zombie> zombiesList = new ArrayList<Zombie>();
        for (int i = 0; i < 100; i ++) {
            Zombie zombie = masterZombie.clone();
            zombie.setVariant(ZombieVariant.values()[new Random().nextInt(ZombieVariant.values().length)]);
            zombie.setPosition(new Random().nextInt(100));
            zombie.setDamage(new Random().nextInt(50));
            zombie.setHealth(new Random().nextInt(100));
            zombiesList.add(zombie);
        }
        System.out.println("Generated 100 zombie clones fastly");
    }
}
