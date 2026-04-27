import java.util.Scanner;
public class SubStringCount{
    static int subStringCount(String str , String sub){
        int count = 0;
        for(int i = 0 ; i <=  str.length() - sub.length();i++){
            String window = str.substring( i , i + sub.length());
            if(sub.equals(window)){
                count++;
            } 
        }
        return count;
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = scan.nextLine();
        System.out.print("enter the substring : ");
        String sub = scan.nextLine();
        System.out.print("the occurance of the sub string is  "+subStringCount(str,sub));
    }
}