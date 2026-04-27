import java.util.Scanner;
public class MaxSumOfSubArray{
    static int maxSumOfSubArray(int[] arr , int size , int window){
        int window_sum = 0;
        int max_sum = 0;
        for(int i = 0 ; i < window ; i ++){
            window_sum += arr[i];
        }
        max_sum = window_sum;
        for(int i = window ; i < size ; i ++){
            window_sum += arr[i] - arr[i - window];
            if(window_sum > max_sum){
                max_sum = window_sum;
            }
        }
        return max_sum;
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int size = scan.nextInt();
        System.out.println("enter the elements in the array : ");
        int [] arr = new int[size];
        for (int i = 0;i < size;i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("enter the sub array size : ");
        int sub = scan.nextInt();
        System.out.print("the max sub array sum of given array is : "+maxSumOfSubArray(arr,size,sub));
    }
}