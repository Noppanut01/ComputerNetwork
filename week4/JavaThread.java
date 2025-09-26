public class JavaThread extends Thread {
    int id;
    String name;

    public JavaThread(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void run() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {

        try {
            for (int i = 0; i < Integer.parseInt(args[0]); i++) {
                JavaThread a = new JavaThread(i, "Hello world");
                a.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
