import java.util.*;
public class Reverseastring{
    static void reverse(String str,String rev){
        for (int i=0;i<str.length();i++){
            rev = str.charAt(i) + rev;
        }
        System.out.println(rev);
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a string = ");
        String str = s.nextLine();
        String rev = new String();
        reverse(str,rev);
    }
}
