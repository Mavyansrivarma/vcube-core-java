package java_programs;
import java.util.*;

public class PascalTriangle1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter a number");
		int num = sc.nextInt();
		for(int i = 0 ; i <num ; i++) {
			for(int j = 0 ; j <num -i - 1 ; j++) {
				System.out.print(" ");
			}
			int x = 1;
			for(int y = 0 ; y <=i ; y++) {
				System.out.print(x + " ");
				x = x * (i - y) / (y + 1);
			}
			System.out.println();
		}
	}

}
