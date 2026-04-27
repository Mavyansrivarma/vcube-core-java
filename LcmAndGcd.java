import java.util.Scanner;
public class LcmAndGcd{
    static int gcd(int a,int b){
        while(b != 0){
            int temp = b;
            b = b % a;
            a = temp;
        }
        return a;
    }
    static int lcm(int a,int b,int g){
        return (a * b) / gcd(a,b);
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter 1st number : ");
        int num_1 = s.nextInt();
        System.out.println("enter 2nd number : ");
        int num_2 = s.nextInt();
        int g = gcd(num_1,num_2);
        System.out.println("the gcd of "+num_1+" and "+num_2+" is "+g);
        int l = lcm(num_1,num_2,g);
        System.out.println("the lcm of "+num_1+" and "+num_2+" is "+l);
    }
}