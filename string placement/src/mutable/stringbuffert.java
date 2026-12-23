package mutable;

public class stringbuffert {

	public static void main(String[] args) {
		//string buffer is mutable already existing object edit pannalam
		StringBuffer sb=new StringBuffer("java");
        sb.append("programming");
        sb.insert(4,"language");
        System.out.print(sb);
	}

}
