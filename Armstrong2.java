import java.util.*;
public class Armstrong2{
    public static void main(String[]args){
        Scanner s  = new Scanner(System.in);
        System.out.print("enter a number= ");
        int num = s.nextInt();
        int comp = num;
        int digit = num;
        int count = 0;
        int dig_sum = 0;
        while (num > 0){
            num /= 10;
            count++;
        }
        int temp = count;
        while (digit > 0){
            count = temp;
            int pow = 1;
            int rem = digit % 10;
            while (count > 0){
                pow *= rem;
                count--;
            }
            dig_sum += pow;
            digit /= 10;
        }
        if(dig_sum == comp){
            System.out.print("armstrong");
        }
        else{
            System.out.print("not");
        }

    }
}
