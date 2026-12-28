package mamgivingquestion;

public class percentageofmarksabove75 {

	public static void main(String[] args) {
		int[] s = {85, 90, 45, 76, 98, 60};
		int count=0;
		for (int i=0;i<s.length;i++) {
			if(s[i]>75) {
				count=count+1;
			}
		}
		double precentage=(double)count/s.length*100;
		System.out.println(precentage+"%");

	}

}
