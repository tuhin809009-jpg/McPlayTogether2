package com.lifesim.model;

import java.io.Serializable;
import java.util.Random;

public class Relationship implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Type {
        FRIEND("Friend"),
        BEST_FRIEND("Best Friend"),
        PARTNER("Partner"),
        SPOUSE("Spouse"),
        RIVAL("Rival");

        private final String label;
        Type(String label) { this.label = label; }
        public String getLabel() { return label; }
    }

    private static final String[] FIRST_NAMES = {
        "Alex", "Jordan", "Taylor", "Morgan", "Casey", "Riley", "Quinn",
        "Avery", "Charlie", "Dakota", "Emery", "Finley", "Harper", "Jamie",
        "Kendall", "Logan", "Micah", "Noel", "Parker", "Reese", "Sage",
        "Sam", "Robin", "Drew", "Pat", "Lee", "Kim", "Chris", "Dana", "Terry"
    };

    private final String name;
    private Type type;
    private int affection;

    public Relationship(String name, Type type, int affection) {
        this.name = name;
        this.type = type;
        this.affection = Math.max(0, Math.min(100, affection));
    }

    public static Relationship createRandom(Random random) {
        String name = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        return new Relationship(name, Type.FRIEND, 30 + random.nextInt(30));
    }

    public void interact(int charisma) {
        int boost = 5 + (charisma / 20);
        affection = Math.min(100, affection + boost);
        updateType();
    }

    public void neglect() {
        affection = Math.max(0, affection - 3);
        updateType();
    }

    private void updateType() {
        if (type == Type.RIVAL) return;
        if (type == Type.SPOUSE) return;

        if (affection >= 80) {
            if (type == Type.PARTNER) {
                type = Type.SPOUSE;
            } else {
                type = Type.BEST_FRIEND;
            }
        } else if (affection >= 60) {
            type = Type.BEST_FRIEND;
        } else if (affection < 15) {
            type = Type.RIVAL;
        }
    }

    public void startDating() {
        if (affection >= 50 && type != Type.RIVAL) {
            type = Type.PARTNER;
        }
    }

    public String getName() { return name; }
    public Type getType() { return type; }
    public int getAffection() { return affection; }
    public void setAffection(int affection) { this.affection = Math.max(0, Math.min(100, affection)); }

    @Override
    public String toString() {
        return name + " (" + type.getLabel() + " - " + affection + "%)";
    }
}
