import java.util.Scanner;
public class Matrix{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the nunmber of rows = ");
        int rows = s.nextInt();
        System.out.println("enter the number of columns =");
        int columns = s.nextInt();
        int[][] arr = new int[rows][columns];
        System.out.println("enter the elements in the matrix = ");
        for(int i = 0;i < rows;i++){
            for(int j = 0;j < columns;j++){
                arr[i][j] = s.nextInt();
            }
        }
        System.out.println("the given matrix is");
        for(int i = 0;i < rows;i++){
            for(int j = 0;j < columns;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
   }
}
