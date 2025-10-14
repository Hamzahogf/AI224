// This program was written by Dr.Lounis Karim, edited by Student.Ahmed Fouatih Hamza Faiz,   Operating Systems 2Y
// This program implment the Reader class Thread strategy (in scenario of Writers have priority)

public class Writer extends Thread 
{
  // needed variables
  int myName; 
  RandomSleep rSleep; 

  // customized constructor
  public Writer(int name) {
    myName = name; 
    rSleep = new RandomSleep();   
  }  

  // main code
  public void run () {
    for (int I = 0;  I < 5; I++) 
    {

      // printing some statics
      System.out.println("Writer " + myName + " wants to write");

      // P(mutex)
      try{
      	Synch.mutex.acquire();
      } catch(Exception e) {}

      // + for opitmitzing , if AR or AW  , then WW++ ,else just get the key and write 
      if(Synch.active_readers + Synch.active_writers > 0 )
      {
        Synch.waiting_writers++;
      } else
      {
        Synch.active_writers++;
        Synch.ok_to_write.release();
      }

      // V(mutex)
      Synch.mutex.release();

      // P(ok to write)
      try
      {
        Synch.ok_to_write.acquire();        
      } catch(Exception e) {}

      // printing some statics , simulating writing
      System.out.println("Writer " + myName + " is now writing");
      rSleep.doSleep(1, 200);
      System.out.println("Writer " + myName + " is finished writing");

      // P(mutex)
      try
      {
        Synch.mutex.acquire();
      } catch(Exception e) {}

      // after finishing writing , decrment AW
      Synch.active_writers--;

      // checking if WW then release the key V(ok to write), else check if WR, then release for all of them their key
      if(Synch.waiting_writers > 0) {
        Synch.active_writers++;
        Synch.waiting_writers--;
        Synch.ok_to_write.release();
      } else if(Synch.waiting_readers > 0)
      {
        while (Synch.waiting_readers > 0) {
          Synch.waiting_readers--;
          Synch.active_readers++;
          Synch.ok_to_read.release();
        }
      }

      // V(mutex)
      Synch.mutex.release();

      // simulating doing some stuffs
      rSleep.doSleep(1, 1000);
    } 
  }  
}