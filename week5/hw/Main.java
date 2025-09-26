public class Main {
    public static void main(String[] args) throws InterruptedException {
        if (args.length == 1) {
            try {
                int n = Integer.parseInt(args[0]);
                Warehouse w = new Warehouse(n);
                Producer p[] = new Producer[5];
                Consumer c[] = new Consumer[5];
                for (int i = 0; i < 5; i++) {
                    p[i] = new Producer(w, i + 1);
                    c[i] = new Consumer(w, i + 1);
                    p[i].start();
                    c[i].start();
                    p[i].join();
                    c[i].join();

                }
            } catch (NumberFormatException e) {
                System.out.println("Usage : java Main <number>");
            }
        } else {
            System.out.println("Usage : java Main <number>");
        }
    }
}
