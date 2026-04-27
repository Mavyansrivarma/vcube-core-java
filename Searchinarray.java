import java.util.Scanner;
public class Searchinarray{
    static void search(int[]arr,int size,int target){
        int left = 0;
        int right = size - 1;
        int flag = 0;
        while (left <= right){
            if(arr[left] == target){
                System.out.println("the index of the given number "+target+" is "+left);
                flag++;
                break;
            }
            else if(arr[right] == target){
                System.out.println("the index of the given number "+target+" is "+right);
                flag++;
                break;
            }
            else{
                left++;
                right--;
            }
        }
        if(flag == 0){
            System.out.println("the given number "+target+" is not in the array");
        }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of the array : ");
        int size = s.nextInt();
        int [] arr = new int[size];
        System.out.println("enter the elements in array :");
        for (int i = 0 ; i < size ; i++){
            arr[i] = s.nextInt();
        }
        System.out.println("enter the elemant you need to search :");
        int target = s.nextInt();
        search(arr,size,target);
    }
}
