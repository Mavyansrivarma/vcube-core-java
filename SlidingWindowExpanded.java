import java.util.Scanner;
public class SlidingWindowExpanded{
    static int longestSubArray(int[] arr , int size , int k){
        int window_sum = 0;
        int left = 0;
        int max_length = 0;
        for(int right = 0; right < size ; right++){
            window_sum += arr[right];
            while(window_sum > k){
                window_sum -= arr[left++];
            }
            max_length = Math.max(max_length,right - left + 1);
        }
        return max_length;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of the array : ");
        int size = s.nextInt();
        System.out.println("entre the elements in the array : ");
        int[] arr = new int [size];
        for(int i = 0 ; i < size ; i++){
            arr[i] = s.nextInt();
        }
        System.out.println("enter the value of k : ");
        int k = s.nextInt();
        System.out.println("the longest subarray with the value <= "+k+" is "+longestSubArray(arr,size,k));
    }
}