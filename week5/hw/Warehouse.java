// import java.util.LinkedList;

import java.util.LinkedList;

public class Warehouse {
    int size;
    LinkedList<Integer> storage = new LinkedList<Integer>();

    public Warehouse(int size) {
        this.size = size;
    }

    public synchronized void put(int productID) {
        while (storage.size() >= size) {
            try {
                wait();
            } catch (Exception e) {
            }
        }
        storage.add(productID);
        notifyAll();
    }

    public synchronized int take() {
        while (storage.isEmpty()) {
            try {
                wait();
            } catch (Exception e) {
            }
        }

        notifyAll();
        return storage.removeFirst();
    }
}