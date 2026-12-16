
public class FourTriangle{
	public static void main (String[] args){
		for(int index =0; index < 10; index++){
			for(int count=0; count <=index; count++){
			System.out.print("*");
			}		
			
			
			for(int asterik=10; asterik >index; asterik--){
			  System.out.print(" ");
			}
			for(int terik= 10; terik >index; terik--){
			  System.out.print("*");
			}
			for(int space= 0; space <= index; space++){
			System.out.print(" ");
			}
			for(int space2 =0; space2 <= index; space2++){
			  System.out.print(" ");
			}
			for(int asterik2=10; asterik2 >index; asterik2--){
			  System.out.print("*");
			}
			for(int terik2= 10; terik2 >index; terik2--){
			  System.out.print(" ");
			}
			for(int space3= 0; space3 <= index; space3++){
			System.out.print("*");
			}
		  System.out.println();
		}
	
	}
}
