package org.informatics;

import java.util.HashMap;

public class Store {
    private String name;
    private  HashMap<Item, Integer> inventory = new HashMap<>();

    public Store(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addItem(Item item, int quantity) {
        if (inventory.containsKey(item)) {
            inventory.put(item, inventory.get(item) + quantity);
        } else {
            inventory.put(item, quantity);
        }
    }

    public synchronized void sell(Item item, int qty) {
        int available = inventory.getOrDefault(item, 0);

        if (available >= qty) {
            inventory.put(item, available - qty);
        } else {
            System.out.println("Not enough " + item.getName());
        }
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
