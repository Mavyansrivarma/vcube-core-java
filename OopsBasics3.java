import java.util.Scanner;
class ArrayUtils{
    int[] arr;
    ArrayUtils(int[] arr){
        this.arr = arr;
    }
    int findSecondLargest(){
        int max_1 = Integer.MIN_VALUE;
        int max_2 = Integer.MIN_VALUE;
        for(int i : arr){
            if(i > max_1){
                max_2 = max_1;
                max_1 = i;
            }
            else if(i != max_1 && max_2 < i){
                max_2 = i;
            }
        }
        if(max_2 == Integer.MIN_VALUE){
            System.out.println("there is no second largest number in the array");
            return -1;
        }
        return max_2;
    }
    int[] rotate(int[]arr , int start , int end){
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
    void rotateRightArray(int k){
        k = k % this.arr.length;
        rotate(this.arr,0,this.arr.length - 1);
        rotate(this.arr,0,k-1);
        rotate(this.arr,k,this.arr.length - 1);
    }
    void displayArray(){
        for(int i = 0 ; i < this.arr.length; i++){
            System.out.print(this.arr[i]+" ");
        }
        System.out.println("\nthe second largest number in the array is : "+findSecondLargest());
    }
}
public class OopsBasics3{
    static int[] array(int size,Scanner s){
        int[] arr = new int[size];
        for(int i = 0 ; i < size ; i++){
            arr[i] = s.nextInt();
        }
        return arr;
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of the array : ");
        int size = s.nextInt();
        System.out.println("enter the elements in the array : ");
        int []arr = array(size,s);
        ArrayUtils arrays = new ArrayUtils(arr);
        System.out.println("enter the position to rotate : ");
        int k = s.nextInt();
        arrays.rotateRightArray(k);
        arrays.displayArray();
    }
}