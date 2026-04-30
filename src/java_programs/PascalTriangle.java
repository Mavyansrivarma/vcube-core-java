package java_programs;
import java.util.Scanner;
import java.util.ArrayList;

public class PascalTriangle {

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int num = sc.nextInt();
		for(int i = 0 ; i < num ; i++) {
		ArrayList<Integer> array = new ArrayList<>();
		for(int j = 0 ; j <= i ; j++) {
			if(j == 0 || j == i) {
				array.add(1);
			}
			else {
				array.add(list.get(i - 1).get(j) + list.get(i - 1).get(j-1));		
			}
		}
		list.add(array);
		}
		System.out.println(list);
		sc.close();
	}

}
