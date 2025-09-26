public class MultiThread extends Thread {
    String myName;
    long sleepTime;

    public MultiThread(String myName, long sleepTime) {
        this.myName = myName;
        this.sleepTime = sleepTime;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(myName);
            try {
                Thread.sleep(sleepTime);
            } catch (Exception e) {
            }
        }

    }

    public static void main(String[] args) {
        MultiThread t1 = new MultiThread("-1-", 1000);
        MultiThread t2 = new MultiThread("-2-", 2000);
        MultiThread t3 = new MultiThread("-3-", 3000);

        t1.start();
        t2.start();
        t3.start();
    }
}
