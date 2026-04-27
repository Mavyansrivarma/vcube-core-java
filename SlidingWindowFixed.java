import java.util.Scanner;
public class SlidingWindowFixed{
    static int maxSumOfSubArray(int[]arr , int size , int window){
        if(window > size){
            return -1;
        }
        int window_sum = 0;
        int max_sum = 0;
        for(int i = 0 ; i < window ; i++){
            window_sum += arr[i];
        }
        max_sum = window_sum;
        for(int i = window ; i < size ; i++){
            window_sum += arr[i] - arr[i - window];
            max_sum = Math.max(window_sum , max_sum);
        }
        return max_sum;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of the array : ");
        int size = s.nextInt();
        System.out.println("enter the values in the array : ");
        int[] arr = new int[size];
        for(int i = 0 ; i < size ; i++){
            arr[i] = s.nextInt();
        }
        System.out.println("enter the subarray size : ");
        int window = s.nextInt();
        System.out.println("the max sum of sub array is "+maxSumOfSubArray(arr,size,window));
    }
}