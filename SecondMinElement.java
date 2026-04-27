import java.util.Scanner;
public class SecondMinElement{
    static int sec_Min_Ele(int[] arr,int size){
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int min1 = max;
        int min2 = max;
        for (int i = 0 ; i < size ; i++){
            if(min1 > arr[i]){
                min2 = min1;
                min1 = arr[i];
            }
            else if (min1 < arr[i] && min2 > arr[i]){
                min2 = arr[i];
            }
        }
        return min2;
    }
    public static void main(String[]args){
        Scanner scan =  new Scanner(System.in);
        System.out.print("enter the size of the array: ");
        int size = scan.nextInt();
        System.out.println("enter the elements in the array: ");
        int[]arr = new int[size];
        for(int i = 0; i < size ; i++){
            arr[i] = scan.nextInt();
        }
        System.out.print("the second minimum element in the given array is "+sec_Min_Ele(arr,size));
    }
}