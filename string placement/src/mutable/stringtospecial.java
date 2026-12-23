package mutable;

public class stringtospecial {

	public static void main(String[] args) {
		String s="Hello";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='O'||ch=='U'||ch=='I') {
				result=result+"$";
			}
			else {
				result=result+ch;
			}
		}
		System.out.println(result);
		String m="hello";
		String r=m.replaceAll("[^aeiouAEIOU]","");
		System.out.println(r);	
	}

}
