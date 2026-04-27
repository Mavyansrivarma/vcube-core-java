import java.util.Scanner;
public class MergeTwoArrays{
    static int[]array(){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int size = scan.nextInt();
        System.out.println("entr the elements in the array : ");
        int[] arr = new int[size];
        for(int i = 0; i < size ; i++){
            arr[i] = scan.nextInt();
        }
        return arr;
    }
    static int[] sort(int[] arr){
        for(int i = 0; i < arr.length - 1 ; i++){
            for(int j = i + 1 ; j < arr.length ; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
    static void printer(int[]arr){
        for(int i = 0; i < arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    static void merge(int[]arr1,int[]arr2){
        int index = 0;
        int[]merged = new int[arr1.length + arr2.length];
        int left = 0;
        int right = 0;
        while(left < arr1.length && right < arr2.length){
            if(arr1[left] >= arr2[right]){
                merged[index++] = arr2[right++];
            }
            else{
                merged[index++] = arr1[left++];
            }
        }
        while(left < arr1.length){
            merged[index++] = arr1[left++];
        }
        while(right < arr2.length){
            merged[index++] = arr2[right++];
        }
        printer(merged);
    }
    public static void main(String[]args){
        int []arr1 = array();
        int []arr2 = array();
        arr1 = sort(arr1);
        arr2 = sort(arr2);
        merge(arr1,arr2);
    }
}