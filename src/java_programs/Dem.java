package java_programs;

public class Dem {

	public static void main(String[] args) {
		Dem d1 = new Dem();
		Dem d2 = new Dem();
		System.out.println(d1);
		System.out.println(d2);
		System.out.println("-------------------------");
		d1 = d2;
		d2 = null;
		System.out.println(d1);
		System.out.println(d2);
	}

}
