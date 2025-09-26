import java.io.*;

public class VeryEasy{

	public static void main(String[] args){
		if(args.length != 3){
			System.out.println("Error");
			System.exit(1);
		}
		try{
			int args1 = Integer.parseInt(args[0]);
			float args2 = Float.parseFloat(args[1]);
			String args3 = args[2];
			float sum = args1 + args2;
			String result = sum + args3;
			System.out.println("Result = " + result);
		}
		catch(Exception e){
			System.out.println("Error");
		}	
	}
}
