public class SumThread implements Runnable {
    int from;
    int where;
    long result = 0;

    public SumThread(int from, int where) {
        this.from = from;
        this.where = where;

    }

    public void run() {
        for (int i = from; i <= where; i++) {
            result += i;
        }
    }

    public long getResult() {
        return result;
    }

    public static void main(String[] args) {
        long s = 0;
        SumThread s1 = new SumThread(1, 5000);
        SumThread s2 = new SumThread(5001, 10000);
        Thread t1 = new Thread(s1);
        Thread t2 = new Thread(s2);
        try {
            t1.start();
            t2.start();
            t1.join();
            Thread.sleep(5000);
            t2.join();
            Thread.sleep(5000);
            s = s1.getResult() + s2.getResult();
        } catch (Exception e) {
        }
        System.out.println("Result = " + s);
    }
}