package mamgivingquestion;

public class stringsendingwith {

	public static void main(String[] args) {
		String[] s= {"Apple","orange"};
		
		int count=0;
		for(int i=0;i<s.length;i++) {
			char ch=s[i].charAt(s[i].length()-1);
			if(ch=='a'||ch=='G') {
				count++;
			}
		}
		System.out.println(count);
		

	}
}
