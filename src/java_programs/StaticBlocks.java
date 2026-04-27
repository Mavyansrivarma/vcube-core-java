package java_programs;

public class StaticBlocks {
	static {
		System.out.println("static block is loaded");
	}
	{
		System.out.println("instance block is loaded");
	}
	public static void main(String[] args) {
		System.out.println("main method is loaded");
		StaticBlocks s = new StaticBlocks();
	}

}
