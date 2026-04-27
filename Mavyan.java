public class Mavyan{
    int num;
    static int number;
    public static void main(String [] args){
        number = 10;
        Mavyan m = new Mavyan();
        m.num = 100;
        System.out.println(m.num);
        System.out.println(number);
        
        number = 20;
        Mavyan n = new Mavyan();
        n.num = 200;
        System.out.println(n.num);
        System.out.println(number);
    }
}