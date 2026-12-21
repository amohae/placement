package printarry;
import java.util.*;
public class arrayadeclare {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enten the number:");
		int arr[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0; j<2; j++) {
				
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<2;i++) {
			for(int j=0; j<2; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		

	}

}
