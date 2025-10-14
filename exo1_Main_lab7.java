// This code is prepared by Student.Ahmed Fouatih Hamza Faiz,  Operating Systems 2y
// These program will share a variable and then create 3 threads that will increment it 50000 each one

import java.util.concurrent.Semaphore;

public class exo1_Main_lab7
{
    public static Semaphore S = new Semaphore(1, true); // initilazing the semaphore S := 1
    public static int counter = 0; // initilizing the shared variable (i.e counter := 0)

    // main code
    public static void main(String[] args)
    {
        exo1_Child_lab7 t1 = new exo1_Child_lab7();
        exo1_Child_lab7 t2 = new exo1_Child_lab7();
        exo1_Child_lab7 t3 = new exo1_Child_lab7();

        System.out.println("[Main]>> Incrementing the counter ...");

        t1.start();
        t2.start();
        t3.start();

        try
        {
            t1.join();
            t2.join();
            t3.join();
            
        } catch(Exception e)
        {
            e.printStackTrace();
        }

        // displaying the value of the shared variable
        System.out.println("[counter]>> " + counter + ".");
    }
}