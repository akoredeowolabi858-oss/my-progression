import java.util.Scanner;
public class BarChart{
	public static void main (String[] args){
		Scanner input = new Scanner(System.in);
		int[] numbers= new int[5];
		for(int index=0; index <5; index++){
			System.out.print("enter numbers: ");
			numbers[index]=input.nextInt();
		}
		System.out.println("=======BAR CHART=========");
		
		for(int index=0; index < 5; index++){
			for(int count =0; count< numbers[index]; count++){
			System.out.print("*");
			}
			System.out.println();
		}
	
	}
	}
