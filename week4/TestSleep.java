public class TestSleep {
    public static void main(String[] args) {
        System.out.println("Hello");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }
        System.out.println("Bye");
    }
}
