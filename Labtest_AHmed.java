// These file is developed by Student.Ahmed Fouatih Hamza Faiz,  LAB OS TEST   winter-25
// these programme calculte a mathematic formula using threads and semaphores

import java.util.concurrent.Semaphore;
import java.util.Scanner;

public class Labtest_AHmed {
    static double r, s, t;
    static double mul1, square1, diff1, sum1, quot1, sum2, square2, result;
    static Scanner scanne = new Scanner(System.in);
    static Semaphore res1 = new Semaphore(-1);
    static Semaphore res2 = new Semaphore(0);
    static Semaphore res4 = new Semaphore(0);
    static Semaphore res5 = new Semaphore(-1);
    static Semaphore res6 = new Semaphore(0);
    static Semaphore res7 = new Semaphore(0);
    public static void main(String[] args) throws InterruptedException{
        // user inputs
        System.out.println("==================LAB TEST==================");
        System.out.print("Enter r: ");
        r = scanne.nextDouble();
        System.out.print("Enter s: ");
        s = scanne.nextDouble();
        System.out.print("Enter t: ");
        t = scanne.nextDouble();

        // threads manipulationa and calculation        
        Thread t1 = new Thread(()->{
            mul1 = r * s;
            res1.release();
        });
        Thread t2 = new Thread(()->{
            square1 = r * r;
            res2.release();
        });
        Thread t3 = new Thread(()->{
            try{
                res2.acquire();
                diff1 = square1 - s;
                res1.release();
            } catch(Exception e){
                e.printStackTrace();
            }
        });
        Thread t4 = new Thread(()->{
            try{
                res1.acquire();
                sum1 = mul1 + diff1;
                res4.release();
            } catch(Exception e){
                e.printStackTrace();
            }
        });
        Thread t5 = new Thread(()->{
            try{
                res4.acquire();
                quot1 = sum1 / 2;
                res5.release();
            } catch(Exception e){
                e.printStackTrace();
            }
        });
        Thread t6 = new Thread(()->{
            sum2 = t + r;
            res6.release();
        });
        Thread t7 = new Thread(()->{
            try{
                res6.acquire();
                square2 = Math.sqrt(sum2);
                res5.release();
            } catch(Exception e){
                e.printStackTrace();
            }
        });
        Thread t8 = new Thread(()->{
            try{
                res5.acquire();
                result = square2 + quot1;
                res7.release();
            } catch(Exception e){
                e.printStackTrace();
            }
        });
        Thread t9 = new Thread(()->{
            try{
                res7.acquire();
                System.out.println("Result = " + result);
            } catch(Exception e){
                e.printStackTrace();
            }
        });

        t1.start(); t2.start(); t3.start(); t4.start();
        t5.start(); t6.start(); t7.start(); t8.start();
        t9.start(); t9.join();
        System.out.println("==================END==================");

    }
}