package mamgivingquestion;

public class highestandlowestmarks {

	public static void main(String[] args) {
		int []s= {50,40,70,30};
		int highest=s[0];
		int lowest=s[0];
		for(int i=0;i<s.length;i++) {
			if(s[i]>highest) {
				highest=s[i];
			}
			if(s[i]<lowest) {
				lowest=s[i];
			}
		}
		System.out.println(highest);
		System.out.println(lowest);


	}

}
