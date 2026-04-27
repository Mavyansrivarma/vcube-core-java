package java_programs;

public class Garbage1 {
	protected void finalize() {
		System.out.println("object distroyed");
	}
	
	public static void main(String[] args) {
		Garbage1 gc = new Garbage1();
		
	}

}
