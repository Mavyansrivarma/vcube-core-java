import java.util.Scanner;
public class MatrixMultiplication{
    static int[][]matrix(int rows,int col){
        Scanner scan = new Scanner(System.in);
        int [][] mat = new int[rows][col];
        System.out.println("enter the elements in the matrix");
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < col ; j ++){
                mat[i][j] = scan.nextInt();
            }
        }
        return mat;
    }
    static int[][]matrixMultiplication(int[][] matrix_1 , int[][] matrix_2,int rows1,int col1,int rows2,int col2){
        int[][] result = new int[rows1][col2];
        if(col1 == rows2){
            for(int i = 0 ; i < rows1 ; i++){
                for(int j = 0 ; j < col2 ; j++){
                    for(int k = 0 ; k < rows2 ; k++){
                        result[i][j] += matrix_1[i][k] * matrix_2[k][j];
                    }
                }
            }
        }
        else{
            System.out.println("we can't multiply these matrices !!!");
            return null;
        }
        return result;
    }
    static void matrixPrint(int[][] matrix , int rows , int col){
        System.out.println("matrix after multication is : ");
        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < col ; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the number of rows : ");
        int rows1 = scan.nextInt();
        System.out.print("enter the  number of columns : ");
        int col1 = scan.nextInt();
        int[][]matrix_1 = matrix(rows1,col1);
        System.out.print("enter the number of rows : ");
        int rows2 = scan.nextInt();
        System.out.print("enter the  number of columns : ");
        int col2 = scan.nextInt();
        int[][]matrix_2 = matrix(rows2,col2);
        int[][] result = matrixMultiplication(matrix_1,matrix_2,rows1,col1,rows2,col2);
        if(result != null){
        matrixPrint(result,rows1,col2);
        }
    }
}