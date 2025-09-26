import java.io.*;

public class WriteFile {
    public static void main(String[] args) {
        try {
            String msg = "Hello world";
            File f = new File("myfile.txt");
            FileOutputStream fout = new FileOutputStream(f);
            byte[] b = msg.getBytes();
            for (int i = 0; i < b.length; i++) {
                System.out.println(b[i]);
            }
            fout.write(b);
            fout.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
