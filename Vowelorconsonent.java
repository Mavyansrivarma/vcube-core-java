import java.util.Scanner;
public class Vowelorconsonent{
    static void checkvowel(String str){
        int vowel_count = 0;
        int consonent_count = 0;
        int flag = 0;
        str = str.toLowerCase();
        for (int i = 0;i < str.length();i++){
            char x = str.charAt(i);
            if(x >= 'a' && x <= 'z'){
                switch(x){
                    case 'a':
                    case 'e':
                    case 'i':
                    case 'o':
                    case 'u':
                        vowel_count++;
                        break;
                    default:
                        consonent_count++;
                        break;
                }
            }
            else{
                flag++;
            }
        }
        if(flag > 0){
            System.out.println("special characters can't be counted");
        }
        System.out.println("the total number of vowels in the given string are "+vowel_count);
        System.out.println("the total number of consonents in the given string are "+consonent_count);
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a string : ");
        String str = s.nextLine();
        checkvowel(str);
    }
}
