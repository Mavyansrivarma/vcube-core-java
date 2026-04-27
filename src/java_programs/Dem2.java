package java_programs;
import java.util.*;

public class Dem2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the number : ");
		int num = sc.nextInt();
		System.out.println("---------------------------------");
		for(int i = 0 ; i < num ; i++) {
			for(int j = 0 ; j < num ; j++){
				if(i==j || j == num - 1 - i) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		sc.close();
	}

}
