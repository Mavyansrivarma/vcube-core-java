package in.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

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
			boolean isElement = false;
			for(int j = 0 ; j < size - i - 1 ; j++) {
				if(arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					isElement = true;
				}
			}
			if(! isElement) {
				break;
			}
			
		}
		System.out.println(Arrays.toString(arr));
		sc.close();
	}

}
