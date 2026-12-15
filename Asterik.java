public class Asterik{
	public static void main(String...args){

		for(int count = 0; count < 10; count++){
		for(int index = 1; index< 10; index++){

				if(count%2 == 0){
					System.out.print("* ");
				}
				else{
					System.out.print(" *");
				}
		}
		System.out.println();
		}
	}
}
