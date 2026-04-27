import java.util.Scanner;
import java.util.*;
public class Palindrome{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number=");
        int num=s.nextInt();
        int before = num;
        int rev = 0;
        while (num != 0){
            int rem = num % 10;
            rev = rev * 10 + rem;
            num = num/10;
        }
        if (before == rev){
            System.out.println("the given number is palindrome");
        }
        else{
            System.out.println("the given number is not a palindrome");
        }
    }
}
