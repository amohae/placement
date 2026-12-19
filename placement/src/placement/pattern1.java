package placement;

public class pattern1 {
	
	public static void main(String [] args) {
		
		for(int i=4; i>=1; i--) { //row
//			for(int j=5; j>=1; j--) { //space
//				System.out.print(" ");
//			}
			
			for(int k=1;k<=1*i;k++) { //star 
				System.out.print("* " );
			}
			System.out.println();
		}
		
	}

}
