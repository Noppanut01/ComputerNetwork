import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class JavaBinaryCopy {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Usage : java JavaBinaryCopy <source file> <destination file>");
            } else {
                int n;
                byte[] bs = new byte[16];
                File fs = new File(args[0]);
                File fd = new File(args[1]);
                String out = "";
                FileInputStream fin = new FileInputStream(fs);
                while ((n = fin.read(bs)) > 0) {
                    String data = new String(bs, 0, n);
                    System.out.println(data);
                    out += data;
                }
                fin.close();
                FileOutputStream fout = new FileOutputStream(fd);
                byte[] bd = out.getBytes();
                fout.write(bd);
                fout.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
