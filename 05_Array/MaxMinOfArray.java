import java.util.Scanner;

public class MaxMinOfArray {
    public static void main(String [] args){
        int n, i, max, min;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        n = input.nextInt();

        int[] numbers = new int[n];
       

        System.out.print("Enter numbers: ");
        for(i=0;i<n;i++){
            numbers[i] = input.nextInt();
        }

        max = numbers [0];
        min = numbers [0];

        for(i=1;i<n;i++){
            if(numbers[i]> max){
                max=numbers[i];
            }
            if(numbers[i]< min){
                min=numbers[i];
            }
        }

        System.out.print("Max= " + max + "  Min=" + min);
    }
}