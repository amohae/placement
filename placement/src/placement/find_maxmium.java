package placement;
import java.util.*;
public class find_maxmium {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
//		int d = sc.nextInt();
		if (a>b && a>c ) {
			System.out.println("Maximum number is:"+a);
		}
		else if(b>a && b>c ) {
			System.out.println("Maximum number is:"+b);
		}
		else {
			System.out.println("Maximum number is:"+c);
		}
		sc.close();
	}

}

//package placement;
//
//import java.util.Scanner;
//
//public class find_maxmium{
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter 4 numbers:");
//
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int c = sc.nextInt();
//        int d = sc.nextInt();
//
//        if (a >= b && a >= c && a >= d) {
//            System.out.println("Maximum: " + a);
//        }
//        else if (b >= a && b >= c && b >= d) {
//            System.out.println("Maximum: " + b);
//        }
//        else if (c >= a && c >= b && c >= d) {
//            System.out.println("Maximum: " + c);
//        }
//        else {
//            System.out.println("Maximum: " + d);
//        }
//
//        sc.close();
//    }
//}
