import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.*;

public class JavaBinaryCopy {

    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Usage : java Javabinary ....");
                System.exit(1);
            }
            int n;
            byte[] b = new byte[16];
            String msg;
            FileInputStream fs = new FileInputStream(args[0]);
            FileOutputStream fd = new FileOutputStream(args[1]);
            while ((n = fs.read(b)) > 0) {

            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}