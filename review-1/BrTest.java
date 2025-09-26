import java.io.*;

public class BrTest {
    public static void main(String[] args) {
        try {
            String msg;
            File f = new File("myfile.txt");
            try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f)))) {
                while ((msg = br.readLine()) != null) {
                    System.out.println(msg);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
