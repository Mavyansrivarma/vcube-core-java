import java.util.Scanner;
class StringAnalyzer{
    String text;
    StringAnalyzer(String text){
        this.text = text;
    }
    int countVowels(){
        int count = 0;
        for(int i = 0 ; i < this.text.length() ; i++){
            char ch = Character.toLowerCase(this.text.charAt(i));
            switch(ch){
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u': count++; break;
                default : break;
            }
        }
        return count;
    }
    int countWords() {
        if(this.text.trim().isEmpty()) return 0;
        String[] words = this.text.trim().split("\\s+");
        return words.length;
    }
    String reverseString(){
        String str = "";
        for(int i = 0 ; i < this.text.length() ; i++){
            str = this.text.charAt(i) + str;
        }
        return str;
    }
    void displayAnalysis(){
        System.out.println("Original :"+this.text);
        System.out.println("Vowels :"+countVowels());
        System.out.println("Words :"+countWords());
        System.out.println("Reversed :"+reverseString());
    }
}
public class OopsBasics2{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the string : ");
        String text = s.nextLine();
        StringAnalyzer str = new StringAnalyzer(text);
        str.displayAnalysis();
    }
}