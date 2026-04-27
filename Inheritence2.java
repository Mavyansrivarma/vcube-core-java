class Animals{
    void eat(){
        System.out.println("all animals eat !!!");
    }
}
class Dogs extends Animals{
    void bark(){
        System.out.println("all dogs bark 1 !!!");
    }
}
class Puppies extends Dogs{
    void bark(){
        System.out.println(" bark modified !!!");
    }
}
class Cats extends Animals{
    void drink(){
        System.out.println("cats drinks milk");
    }
}
public class Inheritence2{
    public static void main(String[]args){
        Puppies p = new Puppies();
        Cats c = new Cats();
        p.eat();
        p.bark();
        c.eat();
        c.drink();
    }
}