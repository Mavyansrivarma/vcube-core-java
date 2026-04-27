import java.util.Scanner;
public class Methoddemo{
    static void palindrome(String abc,int flag){
        int left = 0;
        int right = abc.length() - 1;
        while (left < right){
            if (abc.charAt(left) != abc.charAt(right)){
                System.out.println("given string " +abc+ " is not a palindrome");
                flag++;
                break;
            }
            left++;
            right--;
        }
        if (flag == 0){
            System.out.println("given string " +abc+ " is a palindrome");
        }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a string : ");
        String str = s.nextLine();
        int token = 0;
        palindrome(str,token);
    }
}