import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.io.*;

public class FileThreadPool implements Runnable {
    String n;

    public FileThreadPool(String n) {
        this.n = n;
    }

    public void run() {
        System.out.println(n + " --> " + Integer.parseInt(n) * Integer.parseInt(n));
    }

    public static void main(String[] args) {

        try {
            String msg;
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(args[0])));
            ExecutorService executor = Executors.newFixedThreadPool(3);

            while ((msg = br.readLine()) != null) {
                FileThreadPool ft = new FileThreadPool(msg);
                executor.execute(ft);
            }
            executor.shutdown();
        } catch (Exception e) {

        }

    }
}
