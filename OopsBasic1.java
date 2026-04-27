import java.util.Scanner;
class Student{
    String name;
    int[] marks;
    Student(String name,int[]marks){
        this.name = name;
        this.marks = marks;
    }
    double calculateAverage(){
        int avg = 0;
        for(int m : this.marks){
            avg += m;
        }
        return (double)avg/this.marks.length;
    }
    char findGrade(double avg){
        if (avg >= 90) return 'A';
        else if (avg >= 75) return 'B';
        else if (avg >= 50) return 'C';
        else return 'F';
    }
    void displayDetails(){
        double avg = calculateAverage();
        System.out.println(name+" got "+findGrade(avg)+" grade with average of "+avg);
    }
}
public class OopsBasic1{
    static int[] marks(Scanner s){
        int[] marks = new int[5];
        for(int i = 0 ; i < 5 ; i++){
            marks[i] = s.nextInt();
        }
        return marks;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the name of the student : ");
        String name = s.nextLine();
        System.out.println("enter the marks of each subject : ");
        int[]marks = marks(s);
        Student stu = new Student(name,marks);
        stu.displayDetails();
    }
}