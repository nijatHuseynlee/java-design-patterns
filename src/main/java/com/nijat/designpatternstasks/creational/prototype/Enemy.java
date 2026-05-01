package com.nijat.designpatternstasks.creational.prototype;


public abstract class Enemy implements Cloneable {
    private int position;
    private int health;
    private int damage;

    public Enemy() {
        reset();
        load3DModelsAndTextures();
        initializeAIBehavior();
        loadAnimations();
        settingUpEffects();
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Enemy clonedEnemy =  (Enemy) super.clone();
        clonedEnemy.reset();
        return clonedEnemy;
    }

    protected void reset() {
        this.position = 0;
        this.health = 100;
        this.damage = 0;
    }

    private void load3DModelsAndTextures() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void initializeAIBehavior() {
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadAnimations() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void settingUpEffects() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
