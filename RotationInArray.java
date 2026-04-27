import java.util.Scanner;
public class RotationInArray{
    static int[] reverse(int[] arr , int start , int end){
        int left = start;
        int right = end;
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
        for(int i=0 ;i < size ;i++){
            arr[i] = scan.nextInt();
        }
        int start = 0;
        System.out.println("enter the number of positions : ");
        int pos = scan.nextInt();
        pos = pos % size;
        arr = reverse(arr,start,pos - 1);
        arr = reverse(arr,pos,size-1);
        arr = reverse(arr,start,size-1);
        for(int i = 0 ; i < size ;i++){
            System.out.print(arr[i]+" ");
        }
    }
}