package java_programs;
class Palindrome{
	void show() {
		int num = 123;
		int numb = num;
		int n1 = num % 10;
		num = num / 10;
		int n2 = num % 10;
		num = num / 10;
		int n3 = num % 10;
		num = num / 10;
		int newNum = n1 * 100 + n2 * 10 + n3;
		System.out.println(numb == newNum);
	}
}

public class ReverseNumber {

	public static void main(String[] args) {
		Palindrome p = new Palindrome();
		p.show();

	}

}
