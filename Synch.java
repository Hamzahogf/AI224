// This program was written by Dr.Lounis Karim, edited by Student.Ahmed Fouatih Hamza Faiz,   Operating Systems 2Y
// This file defines class "Synch", whiche class contains all the semaphores

import java.util.concurrent.*;

public class Synch {

  // needed variables, semaphors
  public static Semaphore ok_to_read;
  public static Semaphore ok_to_write;
  public static Semaphore mutex;
  public static int waiting_writers = 0;  // WW
  public static int active_writers = 0;   // AW
  public static int waiting_readers = 0;  // WR
  public static int active_readers = 0;   // AR

} 