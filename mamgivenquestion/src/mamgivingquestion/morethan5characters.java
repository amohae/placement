package mamgivingquestion;

public class morethan5characters {

	public static void main(String[] args) {
		String []s= {"Apple","orange","gova","alp"};
		int count=0;
		for(int i=0;i<s.length;i++) {
			if(s[i].length()>=5) {
				count=count+1;
			}
		}
		System.out.println(count);

	}

}
