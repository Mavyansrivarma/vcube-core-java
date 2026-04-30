package java_programs;

public class Garbage1 {
	protected void finalize() {
		System.out.println("object distroyed");
	}
	void show() {
		System.out.println("hey this is Mavyan");
	}
	
	public static void main(String[] args) {
		new Garbage1().show();
		System.gc();
	}

}
