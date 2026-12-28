package mamgivingquestion;

public class differenceofhighestandlowestmarks {

	public static void main(String[] args) {
		int []s= {85, 90, 45, 76, 98, 60};
		int highest=s[0];
		int lowest=s[0];
		
		 for (int i = 1; i <s.length; i++) {

	            if (s[i] > highest) {
	                highest = s[i];
	            }

	            if (s[i] < lowest) {
	                lowest = s[i];
	            }
	        }

	        int diff = highest - lowest;

	        System.out.println("Highest Mark: " + highest);
	        System.out.println("Lowest Mark: " + lowest);
	        System.out.println("Difference: " + diff);

	}

}
