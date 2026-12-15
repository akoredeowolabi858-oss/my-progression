import java.util.Scanner;
public class Bmi{
	public static void main(String...args){
		Scanner input = new Scanner(System.in);
		System.out.print("enter height: ");
			double height = input.nextDouble();
			
			System.out.print("enter weight: ");
			double weight = input.nextDouble();
			
			
		double result = weight/(height * height);
		
		System.out.println("Bmi is: " + result); 
			
			
			
			
}
}
