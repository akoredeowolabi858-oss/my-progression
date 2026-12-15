import java.util.Scanner;
public class Asterik{
	public static void main(String...args){
		Scanner input = new Scanner(System.in);
		System.out.print("enter number: ");
			int number = input.nextInt();
			String result = "";
			
	while(number > 0){
			int answer = number%10; 
			result = answer + " " + result;
			number = number /10;
		}
		
		System.out.println(result);
		
		}
		}
		
