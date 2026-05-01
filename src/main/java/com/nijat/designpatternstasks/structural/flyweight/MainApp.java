package com.nijat.designpatternstasks.structural.flyweight;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainApp {
    public static void main(String[] args) {

        Particle bullet1 = ParticleFactory.createParticle("bullet", "white", "bullet.png", 2);
        Particle smoke1 = ParticleFactory.createParticle("smoke", "gray", "smoke.png", 6);
        Particle bullet2 = ParticleFactory.createParticle("bullet", "white", "bullet.png", 2);
        Particle explosion1 = ParticleFactory.createParticle("explosion", "orange", "explosion.png", 12);
        Particle explosion2 = ParticleFactory.createParticle("explosion", "orange", "explosion.png", 12);
        Particle smoke2 = ParticleFactory.createParticle("smoke", "gray", "smoke.png", 6);


        //rendering
        System.out.println();
        System.out.println("=== Battle Simulation ===");
        bullet1.render(10, 20, -3, 1);
        smoke1.render(50, 80, 0, -1);
        bullet2.render(15, 25, -3, 1);
        explosion1.render(100, 100, 2, -2);
        explosion2.render(105, 98, -1, 3);
        smoke2.render(60, 90, 0, -1);

        List<Particle> particles = new ArrayList<>(List.of(bullet1, smoke1, bullet2, explosion1, explosion2, smoke2));

        Set<ParticleType> uniqueParticleTypes = new HashSet<>();

        for(Particle particle: particles) {
            uniqueParticleTypes.add(particle.getType());
        }

        System.out.println();
        System.out.println("=== Memory Report ===");
        System.out.println("Total particles rendered: " + particles.size());
        System.out.println("Unique particle type objects: " + uniqueParticleTypes.size());
        System.out.println("Objects saved: " + (particles.size() - uniqueParticleTypes.size()));
    }
}
