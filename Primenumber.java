import java.util.*;
public class Primenumber{
    static void primecheck(int n){
        int count = 1;
        for (int i = 2;i < Math.sqrt(n) ;i++){
            if(n%i == 0){
                count ++;
            }
        }
        if (count > 1){
            System.out.println("the given number is not prime");
        }
        else{
            System.out.println("the given number is prime");
        }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number = ");
        int num = s.nextInt();
        primecheck(num);
    }
}
