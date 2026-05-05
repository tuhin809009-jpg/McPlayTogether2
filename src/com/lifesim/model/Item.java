package com.lifesim.model;

import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Category {
        FOOD, MEDICINE, BOOK, ENTERTAINMENT, FITNESS, LUXURY
    }

    private final String name;
    private final String description;
    private final int price;
    private final Category category;
    private final String statAffected;
    private final int statBoost;

    public Item(String name, String description, int price, Category category,
                String statAffected, int statBoost) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.statAffected = statAffected;
        this.statBoost = statBoost;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public Category getCategory() { return category; }
    public String getStatAffected() { return statAffected; }
    public int getStatBoost() { return statBoost; }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }

    public static Item[] getShopItems() {
        return new Item[] {
            new Item("Burger", "A greasy burger. Fills you up.", 8, Category.FOOD, "hunger", 25),
            new Item("Salad", "Healthy and light.", 12, Category.FOOD, "hunger", 15),
            new Item("Steak Dinner", "A fine dining experience.", 45, Category.FOOD, "hunger", 40),
            new Item("Pizza", "Cheesy goodness.", 15, Category.FOOD, "hunger", 30),
            new Item("Sushi Platter", "Fresh and delicious.", 35, Category.FOOD, "hunger", 35),
            new Item("Energy Drink", "Boost your energy!", 5, Category.FOOD, "energy", 20),
            new Item("Coffee", "A strong espresso.", 4, Category.FOOD, "energy", 15),
            new Item("Vitamins", "Daily multivitamins.", 15, Category.MEDICINE, "health", 10),
            new Item("First Aid Kit", "Basic medical supplies.", 30, Category.MEDICINE, "health", 25),
            new Item("Premium Medicine", "Doctor-prescribed.", 80, Category.MEDICINE, "health", 50),
            new Item("Herbal Tea", "Relaxing and healing.", 8, Category.MEDICINE, "health", 8),
            new Item("Novel", "An engaging fiction book.", 20, Category.BOOK, "intelligence", 5),
            new Item("Textbook", "Advanced learning material.", 50, Category.BOOK, "intelligence", 12),
            new Item("Online Course", "Structured learning.", 100, Category.BOOK, "intelligence", 20),
            new Item("Encyclopedia", "A wealth of knowledge.", 75, Category.BOOK, "intelligence", 15),
            new Item("Movie Ticket", "Enjoy a movie!", 15, Category.ENTERTAINMENT, "happiness", 15),
            new Item("Concert Ticket", "Live music experience.", 60, Category.ENTERTAINMENT, "happiness", 30),
            new Item("Video Game", "Hours of fun.", 40, Category.ENTERTAINMENT, "happiness", 20),
            new Item("Vacation Package", "A relaxing getaway.", 200, Category.ENTERTAINMENT, "happiness", 50),
            new Item("Spa Day", "Ultimate relaxation.", 80, Category.ENTERTAINMENT, "happiness", 35),
            new Item("Gym Membership", "Monthly gym access.", 30, Category.FITNESS, "fitness", 10),
            new Item("Home Weights", "Build a home gym.", 100, Category.FITNESS, "fitness", 20),
            new Item("Yoga Mat", "For daily stretching.", 25, Category.FITNESS, "fitness", 8),
            new Item("Protein Shake", "Muscle recovery.", 10, Category.FITNESS, "fitness", 5),
            new Item("Sports Equipment", "For various sports.", 60, Category.FITNESS, "fitness", 15),
            new Item("Designer Watch", "A luxury timepiece.", 300, Category.LUXURY, "happiness", 25),
            new Item("New Car", "A shiny new car!", 5000, Category.LUXURY, "happiness", 40),
            new Item("House Upgrade", "Improve your living space.", 10000, Category.LUXURY, "happiness", 60),
        };
    }
}
