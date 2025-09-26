import java.net.*;

public class TestJava {
    public static void main(String[] args) {
        try {
            try (Socket socket = new Socket("127.0.0.1", 80)) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
