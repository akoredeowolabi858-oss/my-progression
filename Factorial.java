import java.util.Scanner;

public class Factorial{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int result = 1;
        System.out.print("Enter number: ");
        int factorial = input.nextInt();
        
        
        for(int index = factorial; index > 0; index--){
        	result*=index;
        }
        System.out.printf("the factorial of %d is %d%n" , factorial , result);
        }
        }
