package org.informatics;

import java.util.HashMap;

public class Store {
    private String name;
    private HashMap<Item, Integer> inventory = new HashMap<>();

    public Store(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public synchronized void addItem(Item item, int quantity) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (inventory.containsKey(item)) {
            inventory.put(item, inventory.get(item) + quantity);
        } else {
            inventory.put(item, quantity);
        }
    }

    public int getQuantity(Item item) {
        return inventory.getOrDefault(item, 0);
    }

    public void setQuantity(Item item, int quantity) {
        inventory.put(item, quantity);
    }

    public void printStock() {
        System.out.println(name + ":");
        for (Item item : inventory.keySet()) {
            System.out.println(item.getName() + ": " + inventory.get(item));
        }
    }

    @Override
    public String toString() {
        return "Store{" +
                "name='" + name + '\'' +
                ", inventory=" + inventory +
                '}';
    }
}