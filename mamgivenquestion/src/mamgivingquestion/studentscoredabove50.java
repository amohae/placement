package mamgivingquestion;

public class studentscoredabove50 {

	public static void main(String[] args) {
		int []s= {50,40,70,30};
		int count=0;
		for (int i=0;i<s.length;i++) {
			if(s[i]>50) {
				
				count=count+1;
			}
			
		}
		System.out.println("more than 50:"+count);

	}

}
