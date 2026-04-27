import java.util.Scanner;
public class SortingAnArray{
    static void sort(int[] arr , int size){
        for(int i = 0; i < size - 1 ; i++){
            for(int j = i + 1 ; j < size ; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("array after sorting : ");
        for(int i = 0 ; i < size ; i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int size = scan.nextInt();
        System.out.println("entr the elements in the array : ");
        int[] arr = new int[size];
        for(int i = 0; i < size ; i++){
            arr[i] = scan.nextInt();
        }
        sort(arr,size);
    }
}