import java.io.File;
import java.io.FileInputStream;

public class ReadFile {
    public static void main(String[] args) {
        try {
            int n;
            byte[] b = new byte[16];
            // File f = new File("myfile.txt");
            FileInputStream fin = new FileInputStream("myfile.txt");
            while ((n = fin.read(b)) > 0) {
                // System.out.println("n : " + n);
                String data = new String(b, 0, n);
                System.out.println(data + ", " + n);
                // System.out.println("=============");
            }
            fin.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
