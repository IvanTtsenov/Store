package org.informatics;

import java.math.BigDecimal;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Item bread = new Item("Bread", new BigDecimal("1.50"));
        Item milk = new Item("Milk", new BigDecimal("2.80"));

        Store store = new Store("My Store");
        store.addItem(bread, 20);
        store.addItem(milk, 10);
        store.addItem(bread, 5);    // should become 25, not 5

        Client ivan = new Client("Ivan");
        ivan.addItem(bread, 2);
        ivan.addItem(milk, 1);
        ivan.addItem(bread, 3);     // should become 5

        System.out.println("Before: " + store);
        System.out.println(ivan);

        for (Map.Entry<Item, Integer> entry : ivan.getProducts().entrySet()) {
            store.sell(entry.getKey(), entry.getValue());
        }

        System.out.println("After: " + store);

        store.sell(milk, 100);      // should print "Not enough Milk"
    }
}