class Animals{
    void eat(){
        System.out.println("Animals eat");
    }
}
class Dog extends Animals{
    void bark(){
        System.out.println("dogs bark");
    }
}
public class Inheritence1{
    public static void main(String[]args){
        Dog d = new Dog();
        d.bark();
        d.eat();
    }
}