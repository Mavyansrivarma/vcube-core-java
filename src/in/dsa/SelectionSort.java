package in.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of the array : ");
		int size = sc.nextInt();
		int [] arr = new int[size];
		System.out.println("enter the elements in the array: ");
		for(int i = 0 ; i < size ; i++) {
			arr[i] = sc.nextInt();
		}
		for(int i = 0 ; i < size - 1 ; i++) {
			int minIndex = i;
			for(int j = i + 1 ; j < size ; j++) {
				if(arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			if(minIndex != i) {
				int temp = arr[i];
				arr[i] = arr[minIndex];
				arr[minIndex] = temp;
			}
		}
		System.out.println(Arrays.toString(arr));
		sc.close();

	}

}
