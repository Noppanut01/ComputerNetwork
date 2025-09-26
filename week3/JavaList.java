import java.io.File;

public class JavaList {
    public static void main(String[] args) {
        try {
            if (args.length != 1) {
                System.out.println("Usage : JavaList <File/Directory Name");
                System.exit(1);
            } else {
                File f = new File(args[0]);
                if (!f.exists()) {
                    System.out.println("File not found");
                } else if (f.isDirectory()) {
                    File list[] = f.listFiles();
                    for (int i = 0; i < list.length; i++) {
                        if (list[i].isFile()) {
                            System.out.println(list[i].getName() + " is a file = " + list[i].length() + " Bytes");
                        } else if (list[i].isDirectory()) {
                            System.out.println(list[i].getName() + " is a directory");
                        }
                    }
                } else if (f.isFile()) {
                    System.out.println(f.getName() + " is a file = " + f.length() + " Bytes");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
