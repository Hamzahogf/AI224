import java.util.Scanner;

class exo2_3_lab2{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String x = s.nextLine();
        String one = x.substring(0, x.length()/2);
        String two;
        if(x.length() % 2 == 0){
            two = x.substring(x.length()/2);
        } else {
            two = x.substring(x.length()/2 + 1);
        }
        String two_ = new StringBuilder(two).reverse().toString();
        if(one.equals(two_)){
            System.out.println("yes are!");
        }else{
            System.out.println("no arent!");
        }
    }
}