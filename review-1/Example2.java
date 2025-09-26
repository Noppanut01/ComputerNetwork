import java.io.*;

public class Example2 {
    public static void main(String[] args) {
        File f = new File("./myDir");
        File list[] = f.listFiles();

        for (int i = 0; i < list.length; i++) {
            if (list[i].isFile()) {
                System.out.println(list[i].getName() + " is a file");
            } else if (list[i].isDirectory()) {
                System.out.println(list[i].getName() + " is a directory");
            } else {
                System.out.println(list[i].getName() + " is a unknown");
            }
        }
    }
}
