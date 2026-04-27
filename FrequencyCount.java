import java.util.Scanner;
public class FrequencyCount{
    static int frequencyCount(int[] arr,int target,int size){
        int left = 0 , right = size-1,count = 0;
        while(left <= right){
            if(left < right){
                if(arr[left] == target){
                    count++;
                }
                if(arr[right] == target){
                    count++;
                }
            }
            else{
                if(arr[left] == target){
                count++;
                }
            }
            left++;
            right--;
        }
        return count;
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int size = scan.nextInt();
        System.out.println("enter the elements in the array : ");
        int [] arr = new int[size];
        for(int i = 0;i < size ; i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("enter the element to know its frequency :");
        int target = scan.nextInt();
        System.out.print("the frequency of the given number " +target+ " is "+frequencyCount(arr,target,size));
    }
}