package mutable;

import java.util.*;

public class emailregex {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the email:");
		String s=sc.nextLine();
		if(s.matches("[a-zA-Z0-9./%+-]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,}")) {
			System.out.println("valide email");
		}
		else {
			System.out.println("not valide email");
		}
		
		

	}

}
