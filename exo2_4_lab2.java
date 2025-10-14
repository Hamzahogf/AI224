import java.util.Scanner;
class exo2_4_lab2{
    public static void main(String[] args){
        System.out.println("enter a positive number :");
        Scanner s = new Scanner(System.in);
        int x = s.nextInt();
        int tempNum = x;
        int sum = 0;
        int prod = 1;
        while(tempNum>0){
            int digit = tempNum % 10;
            sum+=digit;
            prod*=digit;
            tempNum/=10;
        }
        if(sum == prod){
            System.out.println("yes are spy num");
        }else{
            System.out.println("no are not");
        }
        
    }
}