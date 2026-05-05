package com.lifesim.model;

import java.io.Serializable;

public class Stats implements Serializable {
    private static final long serialVersionUID = 1L;

    private int health;
    private int energy;
    private int hunger;
    private int happiness;
    private int intelligence;
    private int fitness;
    private int charisma;

    public Stats() {
        this.health = 100;
        this.energy = 100;
        this.hunger = 80;
        this.happiness = 70;
        this.intelligence = 20;
        this.fitness = 20;
        this.charisma = 20;
    }

    public Stats(int health, int energy, int hunger, int happiness, int intelligence, int fitness, int charisma) {
        this.health = clamp(health);
        this.energy = clamp(energy);
        this.hunger = clamp(hunger);
        this.happiness = clamp(happiness);
        this.intelligence = clamp(intelligence);
        this.fitness = clamp(fitness);
        this.charisma = clamp(charisma);
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    public void modify(String stat, int amount) {
        switch (stat.toLowerCase()) {
            case "health" -> health = clamp(health + amount);
            case "energy" -> energy = clamp(energy + amount);
            case "hunger" -> hunger = clamp(hunger + amount);
            case "happiness" -> happiness = clamp(happiness + amount);
            case "intelligence" -> intelligence = clamp(intelligence + amount);
            case "fitness" -> fitness = clamp(fitness + amount);
            case "charisma" -> charisma = clamp(charisma + amount);
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public boolean isCritical() {
        return health < 20 || hunger < 10 || energy < 5;
    }

    public void applyTimeDegradation() {
        hunger = clamp(hunger - 3);
        energy = clamp(energy - 2);

        if (hunger < 15) {
            health = clamp(health - 2);
            happiness = clamp(happiness - 3);
        }
        if (energy < 10) {
            happiness = clamp(happiness - 2);
        }
        if (hunger == 0) {
            health = clamp(health - 5);
        }
        if (fitness > 50) {
            health = clamp(health + 1);
        }
    }

    public int getHealth() { return health; }
    public int getEnergy() { return energy; }
    public int getHunger() { return hunger; }
    public int getHappiness() { return happiness; }
    public int getIntelligence() { return intelligence; }
    public int getFitness() { return fitness; }
    public int getCharisma() { return charisma; }

    public void setHealth(int health) { this.health = clamp(health); }
    public void setEnergy(int energy) { this.energy = clamp(energy); }
    public void setHunger(int hunger) { this.hunger = clamp(hunger); }
    public void setHappiness(int happiness) { this.happiness = clamp(happiness); }
    public void setIntelligence(int intelligence) { this.intelligence = clamp(intelligence); }
    public void setFitness(int fitness) { this.fitness = clamp(fitness); }
    public void setCharisma(int charisma) { this.charisma = clamp(charisma); }

    @Override
    public String toString() {
        return String.format("HP:%d EN:%d HU:%d HA:%d IQ:%d FI:%d CH:%d",
                health, energy, hunger, happiness, intelligence, fitness, charisma);
    }
}
