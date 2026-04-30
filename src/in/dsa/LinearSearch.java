package in.dsa;
import java.util.Scanner;
public class LinearSearch {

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
		for(int i = 0 ; i < size ; i++)  {
			if(arr[i] == ele) {
				isElement = true;
				System.out.println("element found at the index " + i);
				break;
			}
		}
		if(!isElement) System.out.println("element not found");
		sc.close();
	}

}
