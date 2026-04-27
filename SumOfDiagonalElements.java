import java.util.Scanner;
public class SumOfDiagonalElements{
    static int[][] matrix(int rows , int col){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the elements in the array : ");
        int[][] mat = new int[rows][col];
        for(int i = 0; i < rows ; i++){
            for(int j = 0 ; j < col ; j++){
                mat[i][j] = s.nextInt();
            }
        }
        return mat;
    }
    static void printMatrix(int[][] matrix , int rows , int col){
        for(int i = 0; i < rows; i++){
            for(int j = 0 ; j < col; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void diagonalSum(int[][]matrix , int rows , int cols){
        int left_diagonal_sum = 0;
        int right_diagonal_sum = 0;
        for(int i = 0; i < rows ; i++){
            for(int j = 0 ; j < cols ; j++){
                if(i==j){
                    left_diagonal_sum += matrix[i][j];
                }
            }
        }
        int i = 0 , j = rows -1 ;
        while(i < rows && j >= 0){
            right_diagonal_sum += matrix[i][j];
            i++;
            j--;
        }
        System.out.println("the left diagonal sum is : "+left_diagonal_sum);
        System.out.println("the right diagonal sum is : "+right_diagonal_sum);
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter number of rows: ");
        int rows = s.nextInt();
        System.out.println("enter the number of columns: ");
        int col = s.nextInt();
        int[][] matrix = matrix(rows,col);
        System.out.println("the given matrix is :");
        printMatrix(matrix,rows,col);
        if(rows == col){
        diagonalSum(matrix,rows,col);
        }
        else{
            System.out.println("enter a square matrix!!!");
        }
    }
}