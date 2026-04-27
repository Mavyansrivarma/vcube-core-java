import java.util.Scanner;
public class ReverseAnArray{
    static int[] reverse(int[] arr , int size){
        int left = 0 ;
        int right = size - 1;
        while(left < right){
            int temp = arr[left];
            arr[left++] = arr[right];
            arr[right--] = temp;
        }
        return arr;
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the size of the array : ");
        int size = scan.nextInt();
        System.out.println("enter the elements in the array : ");
        int [] arr = new int[size];
        for(int i = 0 ;i < size ;i++){
            arr[i] = scan.nextInt();
        }
        arr = reverse(arr,size);
        for(int i = 0 ; i < size ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}