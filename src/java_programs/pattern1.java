package java_programs;
import java.util.Scanner;

public class pattern1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the pattern size");
		int n = sc.nextInt();
		for(int i = 1 ; i <= n ; i++) {
			System.out.print("*"+" ");
		}
		System.out.println();
		for(int i = 1 ; i <= n-2; i++) {
			System.out.print("*"+" "+"  ".repeat(n - 2)+"*");
			System.out.println();
		}
		for(int i = 1 ; i <= n ; i++) {
			System.out.print("*"+" ");
		}
		
	}

}
