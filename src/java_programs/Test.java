package java_programs;

public class Test {
	static void show() {
		System.out.println("static method called");
		Test t = new Test();
		t.show2();
		t.show3();
	}
	void show2() {
		System.out.println("first instance method called");
	}
	void show3() {
		System.out.println("second instance method called");
	}
	static{
		show();
	}

	public static void main(String[] args) {

	}

}
