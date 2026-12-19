package placement;
import java.util.*;
public class postive {
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   int a=sc.nextInt();
	   if (a>0) {
		   System.out.println("postive num");
	   }
	   else if(a<0) {
		   System.out.println("negative num");
	   }
	   else {
		   System.out.println("zero");
	   }
	   sc.close();
   }
}
