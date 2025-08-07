import java.util.Scanner;
public class Array2D {
    public static void main(String...args){
        Scanner sc=new Scanner(System.in);
        int [][] arr=new int[4][4];
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                // Simulate input by assigning a value (for example, i * j)
                arr[i][j] =j++; // You can change this logic as needed
            }
        }

        // Display the simulated input values
        System.out.println("Simulated Input Values:");
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <=3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println(); // New line for each row
        }
    }
}
