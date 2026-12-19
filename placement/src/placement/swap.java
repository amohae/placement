package placement;

import java.util.Scanner;

public class swap {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		int a =sc.nextInt();
		int b =sc.nextInt();
		int c=b;
		b=a;
		a=c;
		System.out.println("Swap num A:"+a);
		System.out.println("Swap num B:"+b);
		sc.close();
		
	}

}
