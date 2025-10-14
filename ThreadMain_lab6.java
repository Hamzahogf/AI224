import  java.security.*;
import java.math.BigInteger;

public class ThreadMain_lab6 { 

	public static String challenge = "challenge_sequence";
	public static String captured = "9d0fdfe9fd57262509e7f9bfea70ea5b";
	public static boolean found = false;
    public static long elapsedTime;
    public static long startTime;
	
	public static void main(String[] args) 
	{
		
		ThreadChild_lab6 t_1 = new ThreadChild_lab6(1,'a');
		ThreadChild_lab6 t_2 = new ThreadChild_lab6(2, 'e');
		ThreadChild_lab6 t_3 = new ThreadChild_lab6(3, 'o');
		
		System.out.println("[Main]>> Cracking in progress...");
		
		startTime = System.nanoTime();
		
		t_1.start();
		t_2.start();
		t_3.start();
		
		try{
				t_1.join();
				t_2.join();
				t_3.join();
			
				elapsedTime = System.nanoTime() - startTime;
			
				System.out.println("[Main]>> Cracked in "+elapsedTime/1000000000+" seconds.");
			}
			catch(Exception e){}
		
	}

}