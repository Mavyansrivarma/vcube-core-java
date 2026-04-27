/*import java.util.Scanner;
public class Factorial{
    static int factorial(int num){
        int fact = 1;
        for(int i = 1 ; i <= num ; i++){
            fact *= i;
        }
        return fact;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a number = ");
        int num = s.nextInt();
        System.out.println(factorial(num));
    }
}*/
import java.util.Scanner;
public class Factorial{
    static int factorial(int num){
        if(num == 0 || num == 1){
            return 1;
        }
        else{
        return num * factorial(num - 1);
        }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a number = ");
        int num = s.nextInt();
        System.out.println(factorial(num));
    }
}