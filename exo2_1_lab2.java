import java.util.Scanner;
import java.util.Random;

class exo2_1_lab2 {
    public static void main(String[] args) {
        int i = 1;
        Random a = new Random();
        Scanner s = new Scanner(System.in);
        int x = a.nextInt(100);
        
        while(i<=10){
            System.out.print("guess a num: ");
            int y = s.nextInt();
            if(x == y){
                System.out.println("NICE");
                break;
            }
            i++;
        }
        System.out.println("the number was :"+ i);
        s.close();
    }
}