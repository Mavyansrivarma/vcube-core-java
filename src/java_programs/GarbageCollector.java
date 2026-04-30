package java_programs;

class A {
    A a;
    protected void finalize() {
        System.out.println("object destroyed");
    }
}

class B {
    B b;
    protected void finalize() {
        System.out.println("object destroyed");
    }
}
public class GarbageCollector {
    //protected void finalize() {
      //  System.out.println("object  destroyed");
    //}
    public static void main(String[] args) {
        System.out.println("Main method Started");

        A obj1 = new A();
        B obj2 = new B();

        obj1.a = obj1;
        obj2.b = obj2;

        obj1 = null;
        obj2 = null;

        System.gc();
        System.out.println("Main method Ended");
    }
}
