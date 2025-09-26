import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class JavaTextCopy {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Usage : java JavaBinaryCopy <source file> <destination file>");
            } else {
                String msg;
                File fs = new File(args[0]);
                File fd = new File(args[1]);
                BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(fs)));
                String out = "";
                while ((msg = br.readLine()) != null) {
                    out += msg;
                }
                PrintWriter pout = new PrintWriter(new FileOutputStream(fd));
                pout.print(out);
                pout.flush();
                pout.close();

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
