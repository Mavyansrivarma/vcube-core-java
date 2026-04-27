import java.util.Scanner;
public class IdentityMatrix{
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
    static boolean identityCheck(int[][] mat ,int rows , int col){
        if(rows == col){
            for(int i = 0; i < rows ; i++){
                for(int j = 0 ; j < col ; j++){
                    if(i == j && mat[i][j] == 1){
                        continue;
                    }
                    else if(i != j && mat[i][j] == 0){
                        continue;
                    }
                    else{
                        return false;
                    }
                }
            }
        }
        else{
            return false;
        }
        return true;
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
        if(identityCheck(matrix,rows,col)){
            System.out.println("the given matrix is identity matrix!!!");
        }
        else{
            System.out.println("the given matrix is not an identity matrix!!!");
        }
    }
}