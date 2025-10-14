// These code is prepared by Student.Ahmed Fouatih Hamza Faiz, Operating Systems    winter-2025
// these is the Thread-customized class, for the exo1_Main_lab7 program


public class exo1_Child_lab7 extends Thread
{
    public void run()
    {
        try
        {
            // asquireing the semaphore
            exo1_Main_lab7.S.acquire();
        } catch(Exception e)
        {
            e.printStackTrace();
        }
            // incrementing the shared variable
            for(int i = 0 ; i< 5000; i++)
            {
                exo1_Main_lab7.counter++;
            }

        // releasing the semaphore
        exo1_Main_lab7.S.release();
    } 
}