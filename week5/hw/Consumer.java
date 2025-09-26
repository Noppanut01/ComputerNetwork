// import java.util.*;

import java.util.Random;

public class Consumer extends Thread {
    Warehouse w;
    volatile int consumerID;

    public Consumer(Warehouse w, int cid) {
        this.w = w;
        this.consumerID = cid;
    }

    public void run() {
        Random r = new Random();
        for (int i = 0; i < 10; i++) {
            System.out.println("Consumer #" + consumerID + ": try to take product");
            int id = w.take();
            System.out.println("Consumer #" + consumerID + ": take product with id = " + id);
            try {
                Thread.sleep(r.nextInt(1000));
            } catch (Exception e) {

            }
        }
    }
}