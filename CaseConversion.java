import java.util.Scanner;
public class CaseConversion{
    static String caseconversion(String str){
        String new_string = "";
        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                ch = (char)(ch - 32);
            }
            else{
                ch = (char)(ch + 32);
            }
            new_string += ch;
        }
        return new_string;
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = scan.nextLine(); 
        System.out.print("string after case convertion is : " + caseconversion(str));
    }
}