package org.informatics;

import java.util.HashMap;

public class Client {
    private String name;
    private HashMap<Item, Integer> products = new HashMap<>();

    public Client(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public HashMap<Item, Integer> getProducts() {
        return products;
    }

    public void addItem(Item item, int quantity) {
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
