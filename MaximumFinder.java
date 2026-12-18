import java.util.Scanner;
public class MaximumFinder{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number to find largest: ");
		double num1= input.nextDouble();
		System.out.print("Enter number : ");
		double num2= input.nextDouble();
		System.out.print("Enter number : ");
		double num3= input.nextDouble();
		
		double result = maximum(num1, num2, num3);
		System.out.println("the maximun number is: " + result);
	}
	
	
	
	
		public static double maximum(double x, double y, double z){
			double largest =x;
		if(y > largest){
		largest = y;
		
		}
		if(z> largest){
		largest = z;
		
		}
		return largest;
		
		
		}
}
