import java.util.concurrent.*;
public class ThreadPool implements Runnable{

	public void run(){
		try{
			Thread.sleep(5000);	
		}catch(Exception e){}
	}
	public static void main(String[] args){
		ExecutorService ex = Executors.newFixedThreadPool(5);
		for(int i = 0; i<5;i++){
			ThreadPool t = new ThreadPool();
			ex.execute(t);
		}	
		ex.shutdown();
	}
}

