package in.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of the array : ");
		int size = sc.nextInt();
		int [] arr = new int[size];
		System.out.println("enter the elements in the array : ");
		for(int i = 0 ; i < size ; i++) {
			arr[i] = sc.nextInt();
		}
		for(int i = 1 ; i < size ; i++) {
			int ele = arr[i];
			int j = i - 1;
			while(j >= 0 && arr[j] > ele) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = ele;
		}
		System.out.println(Arrays.toString(arr));
		sc.close();

	}

}
