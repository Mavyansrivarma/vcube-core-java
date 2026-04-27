import java.util.*;
public class Palindrome2{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter the size of the array");
        int size =s.nextInt();
        int[]arr = new int[size];
        System.out.print("enter the elements in array");
        for(int i=0;i < size;i++){
            arr[i] = s.nextInt();
        }
        int left = 0;
        int right = size - 1;
        int token = 0;
        while (left < right){
            if (arr[left] != arr[right]){
                System.out.println("the given number is not a palindrome");
                token ++;
                break;
                }
            else{
                left ++;
                right--;
            }
        }
        if (token == 0){
            System.out.println("the given number is palindrome");
        }
    }
}
