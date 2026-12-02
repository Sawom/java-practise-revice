import java.util.Scanner;

public class MatrixTranspose {
    public static void main(String[] args){
        int row,col,i,j;
        System.out.print("Enter row: ");
        Scanner input = new Scanner(System.in);
        row = input.nextInt();
        System.out.println("Enter col: ");
        col = input.nextInt();

        int [][] matrix = new int [row][col]; 

        System.out.println("Enter numbers: ");
        for(i=0;i<row;i++){
            for(j=0;j<col;j++){
                matrix[i][j] = input.nextInt();
            }
        }


    }
}
