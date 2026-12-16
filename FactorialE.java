import java.util.Scanner;

public class FactorialE {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of terms to calculate: ");
        int terms = input.nextInt();

        double e = 1.0;          
        double factorial = 1.0; 
        int counter = 1;

        while (counter < terms) {
            factorial *= counter;     
            e += 1.0 / factorial;     
            counter++;
        }

        if (terms <= 0) {
            System.out.println("Please enter a positive number of terms.");
        } else {
            System.out.printf("Estimated value of e using %d terms: %.15f%n", terms, e);
            System.out.printf("Actual Math.E value:                    %.15f%n", Math.E);
        }

        
    }
}

