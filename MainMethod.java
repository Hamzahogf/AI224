// This program was written by Dr.Lounis Karim, edited by Student.Ahmed Fouatih Hamza Faiz,   Operating Systems 2Y
// This program simulate when Writers have Priority to write.
// Go to Writer_have_priority.jpg to see the implmentation details.

import java.util.concurrent.*;

public class MainMethod {
  public static void main (String argv[]) 
  {

    // The constructor of the Semaphore class accepts 2 parameters: 
    //     The 1st: an integer that specifies the initial number of permits available,
    //     The 2nd:  a boolean  that will ensure that permits are granted on a FIFO basis if set to true.
    Synch.mutex = new Semaphore(1, true);
    Synch.ok_to_write = new Semaphore(0, true);
    Synch.ok_to_read = new Semaphore(0, true);

    Reader R;  
    Writer W; 

    // Now create several instances of Reader and Writer.
    for (int i=1; i<=8; i++) {
      W = new Writer(i);
            W.start();
      R = new Reader(i);
            R.start();
    }

    System.out.println("This is main speaking");
  } 
} 