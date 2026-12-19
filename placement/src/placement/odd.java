package placement;
import java.util.*;
public class odd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		
		int a = sc.nextInt();
		
		if (a%2==0) {
			System.out.println("even number is :"+a);
		}
		else {
			System.out.println("odd number is :" +a);
		}
		sc.close();

	}

}
