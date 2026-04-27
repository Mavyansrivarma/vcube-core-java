import java.util.Scanner;
class Palindrome{
    int num;
    int palindrome(){
        int temp = num;
        int rev = 0;
        while(temp != 0){
            int rem = temp % 10;
            rev = rev * 10 + rem;
            temp /= 10;
        }
        return rev;
    }
    boolean isPalindrome(){
        return num == palindrome();
    }
}
public class PalindromeUsingOops{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        Palindrome p = new Palindrome();
        System.out.println("enter the number : ");
        p.num = s.nextInt();
        p.palindrome();
        System.out.println("the given number is palindrome : "+p.isPalindrome());
    }
}