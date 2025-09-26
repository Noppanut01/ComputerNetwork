import java.io.*;

public class Example1 {
    public static void main(String[] args) {
        File f = new File("myFile.txt");
        if (!f.exists()) {
            System.out.println("File doesn't exist");
            System.exit(1);
        }
        if (f.isFile()) {
            System.out.println(f.getName() + "is a File");
            System.out.println("File size = " + f.length());

        } else if (f.isDirectory()) {
            System.out.println(f.getName() + "is a directory");
        } else {
            System.out.println("...");
        }
    }
}