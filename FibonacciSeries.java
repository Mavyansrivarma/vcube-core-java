import java.util.Scanner;
public class FibonacciSeries{
    static void fibonacci(int num){
        int temp = num;
        int start = 0;
        int next = 1;
        if (num <= 0){
            System.out.println("this number is not a valid number");
            return;
        }
        System.out.println(start);
        if (num > 1){
            System.out.println(next);
        }
        for (int i = 2 ; i < temp ; i ++){
                num = start + next;
                start = next;
                next = num;
                System.out.println(num);
            }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a number = ");
        int num = s.nextInt();
        fibonacci(num);
    }
}