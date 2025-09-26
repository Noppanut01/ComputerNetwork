public class ThreadHello extends Thread{
	int id;
	int num;
	String str;
	public ThreadHello(int id, int num,String str){
		this.id = id;
		this.num = num;
		this.str = str;
	}
	public void run(){
		for(int i = 0; i < num; i++){
			System.out.println(id + " - " + str);
		}	
	}
	public static void main(String[] args){

		try{
			Thread[] t = new Thread[args.length];
			for(int i = 0; i < args.length; i++){	
				t[i] = new ThreadHello(i,Integer.parseInt(args[i]), "Hello");
				t[i].start();
			}
		}
		catch(Exception e){

		}

	}
}
