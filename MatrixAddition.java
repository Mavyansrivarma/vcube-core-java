import java.util.Scanner;
public class MatrixAddition{
    static int[][] matrix(int rows , int columns){
        Scanner s = new Scanner(System.in);
        int [][]mat = new int[rows][columns];
        System.out.println("enter the elements in the matrix :");
        for (int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < columns ; j++){
                mat[i][j] = s.nextInt();
            }
        }
        return mat;
    }
    static int[][] matrixaddition(int[][]matrix_1,int[][]matrix_2,int rows,int columns){
        Scanner s = new Scanner(System.in);
        int [][]res = new int[rows][columns];
        for (int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < columns ; j++){
                res[i][j] = matrix_1[i][j] + matrix_2[i][j];
            }
        }
        return res;
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number of rows = ");
        int rows = s.nextInt();
        System.out.print("enter the number of columns = ");
        int columns = s.nextInt();
        int[][] matrix_1 = matrix(rows,columns);
        int[][] matrix_2 = matrix(rows,columns);
        int[][] result = matrixaddition(matrix_1,matrix_2,rows,columns);
        System.out.println("the matrix after the addition is:");
        for (int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < columns ; j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
}
