import java.io.*;

public class JavaTextCopy {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Usage : java JavaBinaryCopy <source file> <destination file>");

            } else {
                String data;
                String msg = "";
                File sFile = new File(args[0]);
                File dFile = new File(args[1]);
                BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(sFile)));
                PrintWriter pw = new PrintWriter(new FileOutputStream(dFile));
                while ((data = br.readLine()) != null) {
                    msg += data + "\n";
                }
                pw.print(msg);
                pw.flush();
                pw.close();
            }

        } catch (Exception e) {
        }
    }
}
