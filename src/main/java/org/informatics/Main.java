package org.informatics;

import org.informatics.exceptions.NotEnoughStockException;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Item bread = new Item("Bread", new BigDecimal("1.50"));
        Item milk = new Item("Milk", new BigDecimal("2.80"));

        Store store = new Store("My Store");
        store.addItem(bread, 20);
        store.addItem(milk, 10);
        store.addItem(bread, 5);

        System.out.println("Before: " + store);

        Client ivan = new Client("Ivan");
        ivan.buyItem(store, bread, 2);
        ivan.buyItem(store, milk, 1);
        ivan.buyItem(store, bread, 3);     // Ivan now has 5 bread

        System.out.println(ivan);
        System.out.println("After: " + store);   // bread 20, milk 9

        try {
            ivan.buyItem(store, milk, 100);
        } catch (NotEnoughStockException e) {
            System.out.println(e.getMessage());
        }
    }
}