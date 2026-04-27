import java.util.Scanner;
public class RemoveDuplicates{
    static void duplicate(int[] arr , int size){
        int[] arr_2 = new int[size];
        int index = 0;
        for(int i = 0; i < size ;i++){
            boolean duplicate = false;
            for(int j = 0 ; j < size ;j++){
                if(arr[i] == arr_2[j]){
                    duplicate = true;
                }
            }
            if(!duplicate){
                arr_2[index++] = arr[i];
            }
        }
        System.out.println("array after removing duplicates : ");
        for(int i = 0;i < index;i++){
            System.out.print(arr_2[i]+" ");
        }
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
        duplicate(arr,size);
    }
}