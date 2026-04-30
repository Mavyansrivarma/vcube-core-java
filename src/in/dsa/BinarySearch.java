package in.dsa;
import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
		boolean isElement = false;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of the array : ");
		int size = sc.nextInt();
		int [] arr = new int[size];
		System.out.println("enter the elements in the array: ");
		for(int i = 0 ; i < size ; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("enter the target element : ");
		int ele = sc.nextInt();
		int left = 0 , right = size -1;
		while(left <= right) {
			int mid = left + (right - left ) / 2;
			if(arr[mid] == ele) {
				System.out.println("element is found at the index "+mid);
				isElement = true;
				break;
			}
			else if(arr[mid] > ele) {
				right = mid - 1;
			}
			else {
				left = mid + 1;
			}
		}
		if (!isElement) System.out.println("element not found");
		sc.close();
	}

}
