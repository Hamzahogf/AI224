// This program was written by Dr.Lounis Karim, edited by Student.Ahmed Fouatih Hamza Faiz,   Operating Systems 2Y
// This program implment the Reader class Thread strategy (in scenario of Writers have priority)

public class Reader extends Thread 
{
  // needed variables
  int myName;  
  RandomSleep rSleep;  

  // Customized Constructor
  public Reader(int name) {
    myName = name;  
    rSleep = new RandomSleep(); 
  }

  // Main code
  public void run () {
    for (int I = 0;  I < 5; I++) 
    {

      // printing some statics
      System.out.println("Reader " + myName + " wants to read.  " 
        + "Beforehand, readcount is "  + Synch.active_readers);

      // P(mutex)
      try
      {
      	Synch.mutex.acquire();
      } catch(Exception e) {}

        // + for optimizing, if (AW or WW) then there will be WR++, else just get the key and read
        if(Synch.active_writers + Synch.waiting_writers > 0)
        {
          Synch.waiting_readers++;
        } else 
        {
          Synch.active_readers++;
          Synch.ok_to_read.release();
        }
      
      // V(mutex)
      Synch.mutex.release();

      // P(ok to read)
      try
      {
        Synch.ok_to_read.acquire();
      } catch(Exception e) {}

      // simulation, output the statics
      System.out.println("Reader " + myName + " is now reading.  "
      + "Readcount is " + Synch.active_readers);
      rSleep.doSleep(1, 200);   

      // V(mutex)
      try{
      	Synch.mutex.acquire();
      } catch(Exception e) {}

      // decrement the AR after finishing reading
      Synch.active_readers--;
      
      // print some statics
      System.out.println("Reader " + myName + " is finished reading.  " 
      + "Readcount decremented to " + Synch.active_readers);

      // if there was WW and AR == 0 , just get V(ok to write) for the waiting writers
      if (Synch.waiting_writers > 0 && Synch.active_readers == 0) 
      {
        Synch.active_writers++;
        Synch.waiting_writers--;
        Synch.ok_to_write.release();
      }

      // V(mutex)
      Synch.mutex.release();

      // simulate doing some stuffs
      rSleep.doSleep(1, 1000);
    }
  }
}