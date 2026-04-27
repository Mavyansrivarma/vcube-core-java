import java.util.Scanner;
public class MatrixTranspose{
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
    static int[][] matrixTranspose(int[][] mat ,int rows , int col){
        if(rows == col){
            for(int i = 0; i < rows ; i++){
                for(int j = i + 1 ; j < col ; j++){
                    int temp = mat[i][j];
                    mat[i][j] = mat[j][i];
                    mat[j][i] = temp;
                }
            }
        }
        else{
            System.out.println("enter a square matrix!!!");
            return null;
        }
        return mat;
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
        int[][]res = matrixTranspose(matrix,rows,col);
        if(res != null){
            System.out.println("the matrix after transpose is :");
            printMatrix(res,rows,col);
        }
    }
}