package mamgivingquestion;

public class averagemarks {

	public static void main(String[] args) {
		int []s= {50,40,70,30};
		int sum=0;
		for(int i=0;i<s.length;i++) {
			sum=sum+s[i];
			
		}
		double average=sum/s.length;
		System.out.println(average);

	}

}
