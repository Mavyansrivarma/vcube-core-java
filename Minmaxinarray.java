/*import java.util.Scanner;
public class Minmaxinarray{
    static int maximum(int[]arr,int size){
        int max = arr[0];
        for(int i = 0 ; i < size ; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }
    static int minimum(int[]arr,int size){
        int min = arr[0];
        for(int i = 0 ; i < size ; i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        return min;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of array : ");
        int size = s.nextInt();
        int[] arr = new int[size];
        System.out.println("enter the elements in tha array: ");
        for(int i = 0 ; i < size ; i++){
            arr[i] = s.nextInt();
        }
        System.out.println("minimum element in the array is "+minimum(arr,size));
        System.out.println("maximun element in the array is "+maximum(arr,size));
    }
}*/
import java.util.Scanner;
public class Minmaxinarray{
    static int []minmax(int[]arr,int size){
        int max = arr[0];
        int min = arr[0];
        for(int i = 0 ; i < size ; i++){
            if(max < arr[i]){
                max = arr[i];
            }
            if(min > arr[i]){
                min = arr[i];
            }
        }
        return new int[]{min,max};
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of array : ");
        int size = s.nextInt();
        int[] arr = new int[size];
        System.out.println("enter the elements in tha array: ");
        for(int i = 0 ; i < size ; i++){
            arr[i] = s.nextInt();
        }
        int[] result = minmax(arr,size);
        System.out.println("minimum element in the array is "+result[0]);
        System.out.println("maximun element in the array is "+result[1]);
    }
}


