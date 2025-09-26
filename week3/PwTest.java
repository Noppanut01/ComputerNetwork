import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

public class PwTest {
    public static void main(String[] args) {
        try {
            String msg = "Hello world";
            File f = new File("myfile.txt");
            FileOutputStream fout = new FileOutputStream(f);
            PrintWriter pout = new PrintWriter(fout);
            pout.print(msg);
            pout.flush();
            pout.close();

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
