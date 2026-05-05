package com.lifesim.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int age;
    private final Stats stats;
    private final Career career;
    private final Education education;
    private final Inventory inventory;
    private final List<Relationship> relationships;
    private double money;
    private int totalDaysLived;
    private int currentDay;
    private int currentHour;
    private boolean alive;

    public Person(String name) {
        this.name = name;
        this.age = 18;
        this.stats = new Stats();
        this.career = new Career();
        this.education = new Education();
        this.inventory = new Inventory();
        this.relationships = new ArrayList<>();
        this.money = 100.0;
        this.totalDaysLived = 0;
        this.currentDay = 1;
        this.currentHour = 8;
        this.alive = true;
    }

    public void advanceTime(int hours) {
        currentHour += hours;
        while (currentHour >= 24) {
            currentHour -= 24;
            currentDay++;
            totalDaysLived++;

            if (totalDaysLived % 365 == 0) {
                age++;
            }

            stats.applyTimeDegradation();

            for (Relationship r : relationships) {
                r.neglect();
            }

            if (age > 60) {
                int deathChance = (age - 60) * 2;
                if (Math.random() * 1000 < deathChance) {
                    stats.setHealth(0);
                }
            }
        }

        if (!stats.isAlive()) {
            alive = false;
        }
    }

    public boolean canAfford(double amount) {
        return money >= amount;
    }

    public void spend(double amount) {
        money -= amount;
    }

    public void earn(double amount) {
        money += amount;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public Stats getStats() { return stats; }
    public Career getCareer() { return career; }
    public Education getEducation() { return education; }
    public Inventory getInventory() { return inventory; }
    public List<Relationship> getRelationships() { return relationships; }
    public double getMoney() { return money; }
    public int getTotalDaysLived() { return totalDaysLived; }
    public int getCurrentDay() { return currentDay; }
    public int getCurrentHour() { return currentHour; }
    public boolean isAlive() { return alive; }
    public void setAlive(boolean alive) { this.alive = alive; }

    public String getTimeOfDay() {
        if (currentHour >= 6 && currentHour < 12) return "Morning";
        if (currentHour >= 12 && currentHour < 17) return "Afternoon";
        if (currentHour >= 17 && currentHour < 21) return "Evening";
        return "Night";
    }

    public int getYear() {
        return totalDaysLived / 365 + 1;
    }

    public int getDayOfYear() {
        return (totalDaysLived % 365) + 1;
    }
}
