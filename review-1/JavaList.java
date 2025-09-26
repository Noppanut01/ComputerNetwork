import java.io.File;

public class JavaList {
    public static void main(String[] args) {
        try {
            if (args.length != 1) {
                System.out.println("Usage : JavaList <File>/Directory Name>");
                System.exit(1);
            }
            File f = new File(args[0]);
            if (!f.exists()) {
                System.out.println("File not found");
            } else {
                if (f.isDirectory()) {
                    File listFile[] = f.listFiles();
                    for (int i = 0; i < listFile.length; i++) {
                        if (listFile[i].isDirectory()) {
                            System.out.println(listFile[i].getName() + " is a directory");
                        } else if (listFile[i].isFile()) {
                            System.out
                                    .println(listFile[i].getName() + " is a file = " + listFile[i].length() + " Bytes");
                        } else {
                        }
                    }
                } else if (f.isFile()) {
                    System.out.println(f.getName() + " is a file = " + f.length() + " Bytes");
                }
            }
        } catch (Exception e) {
            System.out.println();
        }
    }
}
