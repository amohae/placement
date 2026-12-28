package mamgivingquestion;

public class searchparticularstring {

	public static void main(String[] args) {
		String s[]= {"Apple","gova","orange"};
		String target="gova";
		boolean found=false;
		for(int i=0;i<s.length;i++) {
			if(s[i].equals(target)) {
				found=true;
				break;
			}
		}
		if (found==true) {
			System.out.println("found");
		}
		else {
			System.out.println("notfound");
		}

	}

}
