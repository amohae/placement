package mamgivingquestion;

public class below35 {

	public static void main(String[] args) {
		int []s= {50,40,70,30};
		int count=0;
		for (int i=0;i<s.length;i++) {
			if(s[i]<35) {
				
				count=count+1;
			}
			
		}
		System.out.println("failed student:"+count);

	}

}
