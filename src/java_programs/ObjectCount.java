package java_programs;

public class ObjectCount {
	static int count = 0;
	{
		count++;
	}

	public static void main(String[] args) {
		
		ObjectCount obj = new ObjectCount();
		ObjectCount obj2 = new ObjectCount();
		ObjectCount obj3 = new ObjectCount();
		ObjectCount obj4 = new ObjectCount();
		System.out.println(obj.count);
	}

}
