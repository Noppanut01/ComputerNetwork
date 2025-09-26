import java.io.*;
import java.net.*;

public class Server2 {
    public static void main(String[] args) {
        ServerSocket server = null;
        try {
            server = new ServerSocket(10000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        while (true) {
            try {
                Socket s = server.accept();
		BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
		PrintWriter pw = new PrintWriter(s.getOutputStream());
		String login = br.readLine();
		String passwd = br.readLine();
		if(login.equals("admin") && passwd.equals("admin")){
			pw.println("OK");
		}	else{
			pw.println("NO");
			}
		pw.flush();
		pw.close();
		br.close();
                s.close();

	
	    } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
