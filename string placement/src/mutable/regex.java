package mutable;

public class regex {

	public static void main(String[] args) {
		String s="abjviotr12345";
		if(s.matches("[0-9a-zA-Z]+")) {
			System.out.println("only number");
		}
		else {
			System.out.println("contain other charater");
		}

	}

}
