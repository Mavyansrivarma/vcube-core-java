import java.util.Scanner;
public class SpiralMatrix{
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
        for(int i = 0; i < rows ; i++){
            for(int j = 0 ; j < col ; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void spiralMatrix(int[][] matrix , int rows , int cols){
        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;
        while(top <= bottom && left <= right){
            for(int i = left ; i <= right ; i ++){
                System.out.print(matrix[top][i]+" ");
                }
                top++;
            for(int i = top;i <= bottom; i++){
                System.out.print(matrix[i][right]+" ");
                }
                right--;
            if(top <= bottom){
                for(int i = right ; i >= left ; i--){
                    System.out.print(matrix[bottom][i]+" ");
                }
                bottom--;
            }
            if(left <= right){
                for(int i = bottom ; i >= top ; i--){
                    System.out.print(matrix[i][left]+" ");
                }
                left++;
            }
        }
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
        System.out.println("the spiral matrix is : ");
        spiralMatrix(matrix,rows,col);
    }
}