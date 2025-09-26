import java.io.*;
public class Power2{
	public static void main(String[] args){
		try{
			File fs = new File(args[0]);
			File fd = new File(args[1]);
			String msg = "";
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(fs)));
			PrintWriter pw = new PrintWriter(new FileOutputStream(fd));
			while((msg = br.readLine()) != null){
				pw.println(Integer.parseInt(msg) * Integer.parseInt(msg));
			}
			pw.close();
			br.close();
		}catch(Exception e){

		}	
	}
}
