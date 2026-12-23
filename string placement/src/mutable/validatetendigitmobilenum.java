package mutable;
import java.util.*;
public class validatetendigitmobilenum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.print("enter the num:");
        String s=sc.nextLine();
        if(s.matches("[0-9]{10}+")) {
        	System.out.println("valide mobile num");
        }
        else {
        	System.out.println("not valide mobile num");

        }
	}

}
