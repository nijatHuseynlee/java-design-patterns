package com.nijat.designpatternstasks.structural.flyweight;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ParticleFactory {
    private static final Map<String, ParticleType> particleTypes = new ConcurrentHashMap<>();

    public static synchronized Particle createParticle(String type, String color, String texture, int size) {
        String key = type + ":" + color + ":" + texture + ":" + size;
        ParticleType pt;

        if(particleTypes.containsKey(key)) {
            System.out.println("[ParticleFactory] Reusing existing particle type: " + type);

            pt = particleTypes.get(key);
        } else {
            System.out.println("[ParticleFactory] Creating new particle type: " + type);
            pt = new ParticleType(type, color, texture, size);
            particleTypes.put(key, pt);
        }

        return new Particle(pt);
    }
}
