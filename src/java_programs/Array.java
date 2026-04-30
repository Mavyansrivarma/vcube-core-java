package java_programs;
import java.util.*;

public class Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of the array : ");
		int size = sc.nextInt();
		int []arr = new int[size];
		System.out.println("enter the array elements : ");
		for(int i = 0 ; i < size ; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("enter the index : ");
		int index = sc.nextInt();
		for(int i = index ; i < size - 1 ; i++) {
			int temp = arr[i];
			arr[i] = arr[i+1];
			arr[i + 1] = temp;
		}
		arr[size - 1] = 0;
		for(int i : arr) {
			System.out.println(i);
		}
		sc.close();
	}

}
