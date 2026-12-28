package mamgivingquestion;

public class secondhighestmark {

	public static void main(String[] args) {
		int []s= {50,40,70,30};
		int second=Integer.MIN_VALUE;
		int highest=Integer.MIN_VALUE;
		for (int i=0;i<s.length;i++) {
			if(s[i]>highest) {
				second=highest;
				highest=s[i];
			}
			else if(s[i] > second && s[i]<highest) {
				second=s[i];
			}
		}
		System.out.println(second);


	}

}
