package mamgivingquestion;

public class Countstringsvowels {

	public static void main(String[] args) {
		String s="apple,mango,orange";
		String[]words=s.split(",");
		int count=0;
		for (int i=0;i<words.length;i++) {
			char ch=words[i].charAt(0);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
				count++;
			}
		}

		System.out.println(count);

	}

}
