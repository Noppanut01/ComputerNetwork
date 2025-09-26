import java.io.*;

public class PwTest {
    public static void main(String[] args) {
        try {
            String msg = "Hello world PW";
            File f = new File("myfile.txt");
            FileOutputStream fout = new FileOutputStream(f);
            PrintWriter pout = new PrintWriter(fout);
            pout.println(msg);
            pout.flush();
            fout.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
