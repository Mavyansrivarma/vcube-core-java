package java_programs;

import java.util.Random;
import java.util.Scanner;

public class Random_number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random ran = new Random();
		boolean isGame = true ;
		while (isGame) {
			int r = ran.nextInt(10);
			System.out.println(r);
			int count = 0;
			for(int i = 0 ; i < 3 ; i++) {
				System.out.println("enter your guess : ");
				int guess = sc.nextInt();
				if(guess == r) {
					count++;
					System.out.println("Congratulations !!!");
					break;
				}
				else if(guess > r) {
					System.out.println("Your guess is higher than the number! Try again !!!");
				}
				else System.out.println("Your guess is lower than the number! Try again !!! ");
			}
			if(count == 0) {
				System.out.println();
				System.out.println("Your chances are up ,You Lost !!!");
			}
			System.out.println("do you want to play again :");
			sc.nextLine();
			String s = sc.nextLine();
			isGame = s.toLowerCase().equals("yes");
		}

	}

}
