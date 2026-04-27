import java.util.*;
public class Armstrong{
    static int count(int z){
        int count = 0;
        while (z != 0){
            z = z / 10;
            count ++;
        }
        return count;
    }
    static int arms(int y,int n){
        int pov = 1;
        while (n > 0){
            pov *= y;
            n--;
        }
        return pov;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter a number : ");
        int num = s.nextInt();
        int new_num = num;
        int tot_sum = 0;
        int count_of_num = count(new_num);
        while (num != 0){
            int rem = num % 10;
            tot_sum += arms(rem,count_of_num);
            num /= 10;
        }
        if(tot_sum == new_num){
            System.out.println("the given number "+new_num+ " is armstrong");
        }
        else{
            System.out.println("the given number "+new_num+" is not armstrong");
        }
    }
}
