import java.io.File;

public class Ex1 {
    public static void main(String[] args) {
        File f = new File("myfile.txt");
        if (!f.exists()) {
            System.out.println("Files doesn't exist");
            System.exit(1);
        }
        if (f.isFile()) {
            System.out.println(f + " is a File");
            System.out.println("File size = " + f.length());

        } else if (f.isDirectory()) {
            System.out.println(f + " is a Directory");
        } else {
            System.out.println("...");
        }
    }
}