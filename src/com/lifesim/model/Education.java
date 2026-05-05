package com.lifesim.model;

import java.io.Serializable;

public class Education implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Level {
        NONE("No Education", 0, 0),
        HIGH_SCHOOL("High School", 500, 10),
        COLLEGE("College Degree", 2000, 25),
        UNIVERSITY("University Degree", 5000, 40),
        MASTERS("Master's Degree", 10000, 55),
        PHD("PhD", 20000, 70);

        private final String name;
        private final int cost;
        private final int requiredIntelligence;

        Level(String name, int cost, int requiredIntelligence) {
            this.name = name;
            this.cost = cost;
            this.requiredIntelligence = requiredIntelligence;
        }

        public String getName() { return name; }
        public int getCost() { return cost; }
        public int getRequiredIntelligence() { return requiredIntelligence; }
    }

    private Level currentLevel;
    private int studyProgress;
    private boolean isStudying;

    public Education() {
        this.currentLevel = Level.NONE;
        this.studyProgress = 0;
        this.isStudying = false;
    }

    public Level getNextLevel() {
        int nextOrdinal = currentLevel.ordinal() + 1;
        Level[] levels = Level.values();
        if (nextOrdinal < levels.length) {
            return levels[nextOrdinal];
        }
        return null;
    }

    public boolean canEnroll(int intelligence, double money) {
        Level next = getNextLevel();
        if (next == null) return false;
        return intelligence >= next.getRequiredIntelligence() && money >= next.getCost();
    }

    public boolean enroll(int intelligence, double money) {
        if (!canEnroll(intelligence, money)) return false;
        isStudying = true;
        studyProgress = 0;
        return true;
    }

    public boolean study() {
        if (!isStudying) return false;
        studyProgress += 10;

        if (studyProgress >= 100) {
            Level next = getNextLevel();
            if (next != null) {
                currentLevel = next;
            }
            isStudying = false;
            studyProgress = 0;
            return true;
        }
        return false;
    }

    public Level getCurrentLevel() { return currentLevel; }
    public int getStudyProgress() { return studyProgress; }
    public boolean isStudying() { return isStudying; }

    public String getLevelName() { return currentLevel.getName(); }
}
