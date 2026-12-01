import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args){
        int n, i, max, min;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        n = input.nextInt();

        int[] numbers = new int[n];
       

        System.out.print("Enter numbers: ");
        for(i=0;i<n;i++){
            numbers[i] = input.nextInt();
        }

        System.out.print("After reverse: ");
        for(i=n-1;i>=0;i--){
            System.out.print(" "+numbers[i]);
        }

    }
}
