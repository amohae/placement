package mutable;

public class removespecialchar {

	public static void main(String[] args) {
		String s="hello@123";
		String result=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(result);

	}

}
