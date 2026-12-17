import java.util.Scanner;
public class Diamond{
	public static void main (String[] args){
	Scanner input =  new Scanner(System.in);
	System.out.print("Enter number of row: ");
	int row = input.nextInt();
		for(int index =0; index < row-1; index++){
			for(int count=0; count <row-index-1; count++){
			System.out.print(" ");
			}	
			for(int count =0; count<=index; count++){
			System.out.print("* ");
			}
			System.out.println();
			
}
			for(int index =0; index < row; index++){
			for(int count=0; count <=index-1; count++){
			  System.out.print(" ");
			}	
			for(int count =0; count<= row-index-1; count++){
			System.out.print("* ");
			}
			
			System.out.println();
			
			
			
}
}
}
			
