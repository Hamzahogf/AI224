import  java.security.*;
import java.math.*;

public class ThreadChild_lab6 extends Thread
{
	int Identity;
	String pass_test;
	String response_test;
	String character_1;
	String hashed;
	MessageDigest md5;
	
	//Customized constructor for threads
	public ThreadChild_lab6(int id, char c) 
	{
		Identity = id;
		character_1 = String.valueOf(c);
		try{ 
			md5 = MessageDigest.getInstance("MD5");
		} catch (Exception e) {
			System.out.println("[Thread "+ Identity + "] Error initializing MD5: " +e.getMessage());
		}
	}
	
    public void run() {
        char[] chars = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        int length = 6;
        
        String prefix = character_1;
        
        generateCombinations(prefix, chars, length, 0, new char[length]);

        if (!ThreadMain_lab6.found) {
            System.out.println("[Thread " + Identity + "]>> Finished checking all combinations starting with " + character_1);
        }
    }
	private void generateCombinations(String prefix, char[] chars, int length, int position, char[] current) {
        if (ThreadMain_lab6.found) return;
        
        if (position == length) {
            // Build the full password
            String password = prefix + new String(current);
            
            try {
                // Compute hash
                md5.update((password + ThreadMain_lab6.challenge).getBytes(), 0, (password + ThreadMain_lab6.challenge).length());
                String hash = new BigInteger(1, md5.digest()).toString(16);
                
                // Compare with captured hash
                if (hash.equals(ThreadMain_lab6.captured)) {
                    ThreadMain_lab6.found = true;
                    System.out.println("[Thread " + Identity + "]>> Password found: " + password);
                    System.out.println("[Thread " + Identity + "]>> Hash matches: " + hash);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        
        for (int i = 0; i < chars.length; i++) {
            if (ThreadMain_lab6.found) return;
            current[position] = chars[i];
            generateCombinations(prefix, chars, length, position + 1, current);
        }
    }
}
