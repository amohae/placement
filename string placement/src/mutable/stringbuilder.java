package mutable;

public class stringbuilder {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Hello");
		//extra oru object  create panna ma already irukura string modify pannala 
		sb.append("world");
		sb.insert(2,"k");
		sb.delete(0, 6);
		System.out.print(sb);
		

	}

}
