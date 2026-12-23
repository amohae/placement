package mutable;
import java.util.regex.*;

public class regularexpression {

	public static void main(String[] args) {
		String s="Welcome123";
		//to finds to pattern and match
		Pattern p=Pattern.compile("[\\w]+");//for search 
		// \\d digit \\Digit non num \\w full input tha rum
		//+mean 1 are more *mean 0 are more
		Matcher m=p.matcher(s);//for compare
		if(m.find()) {
			System.out.println("number found:"+m.group());
		}

	}

}
