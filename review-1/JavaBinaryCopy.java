import java.io.*;

public class JavaBinaryCopy {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Usage : java JavaBinaryCopy <source file> <destination file>");
                System.exit(1);
            }
            File sFile = new File(args[0]);
            File dFile = new File(args[1]);
            int n;
            byte[] b = new byte[16];
            FileInputStream fin = new FileInputStream(sFile);
            FileOutputStream fout = new FileOutputStream(dFile);
            String msg = "";
            while ((n = fin.read(b)) > 0) {
                String data = new String(b, 0, n);
                msg += data;
            }
            fin.close();
            byte bout[] = msg.getBytes();
            fout.write(bout);
            fout.close();

        } catch (Exception e) {

        }
    }
}
