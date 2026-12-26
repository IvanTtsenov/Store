package org.informatics;

import java.util.HashMap;

public class Client {
    private String name;
    private HashMap<Item, Integer> products = new HashMap<>();

    public Client(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public HashMap<Item, Integer> getProducts() {
        return new HashMap<>(products);
    }

    public void addItem(Item item, int quantity) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (products.containsKey(item)) {
            products.put(item, products.get(item) + quantity);
        } else {
            products.put(item, quantity);
        }
    }

    @Override
    public String toString() {
        return "Client{" +
                "name='" + name + '\'' +
                ", products=" + products +
                '}';
    }
}