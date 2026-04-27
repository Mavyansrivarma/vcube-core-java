package java_programs;

public class GarbageCollector {
	protected void finalize() {
		System.out.println("object distroyed !!!");
	}
	void Satya(){
		System.out.println("Satya is a goooood boy");
	}
	public static void main(String[] args) {
		System.out.println("main method called");
		GarbageCollector gc = new GarbageCollector();
		gc.Satya();
		gc = null;
		System.gc();
	}

}
