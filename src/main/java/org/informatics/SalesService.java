package org.informatics;

import org.informatics.exceptions.NotEnoughStockException;

import java.util.Map;

public class SalesService implements Runnable {
    private final Store store;
    private final Client client;

    public SalesService(Store store, Client client) {
        this.store = store;
        this.client = client;
    }

    @Override
    public void run() {
        for (Map.Entry<Item, Integer> entry : client.getProducts().entrySet()) {
            try {
                sell(entry.getKey(), entry.getValue());
            } catch (NotEnoughStockException e) {
                System.out.println(client.getName() + ": " + e.getMessage());
            }
        }
        System.out.println(client.getName() + " finished on " + Thread.currentThread().getName());
    }

    private void sell(Item item, int quantity) {
        synchronized (store) {
            int available = store.getQuantity(item);
            if (available < quantity) {
                throw new NotEnoughStockException("Not enough " + item.getName()
                        + ": wanted " + quantity + ", available " + available);
            }
            store.setQuantity(item, available - quantity);
        }
    }
}