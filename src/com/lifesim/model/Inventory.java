package com.lifesim.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Integer> items;
    private final Map<String, Item> itemDetails;

    public Inventory() {
        this.items = new HashMap<>();
        this.itemDetails = new HashMap<>();
    }

    public void addItem(Item item) {
        items.merge(item.getName(), 1, Integer::sum);
        itemDetails.put(item.getName(), item);
    }

    public boolean removeItem(String itemName) {
        Integer count = items.get(itemName);
        if (count == null || count <= 0) return false;

        if (count == 1) {
            items.remove(itemName);
        } else {
            items.put(itemName, count - 1);
        }
        return true;
    }

    public boolean hasItem(String itemName) {
        Integer count = items.get(itemName);
        return count != null && count > 0;
    }

    public int getItemCount(String itemName) {
        return items.getOrDefault(itemName, 0);
    }

    public Item getItemDetails(String itemName) {
        return itemDetails.get(itemName);
    }

    public List<Map.Entry<String, Integer>> getAllItems() {
        return new ArrayList<>(items.entrySet());
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int getTotalItems() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }
}
