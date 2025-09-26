public class TwoThead extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("New Thread");
        }
    }

    public static void main(String[] args) {
        TwoThead tt = new TwoThead();
        tt.start();
        for (int i = 0; i < 50; i++) {
            System.out.println("Main Thread");
        }
    }
}