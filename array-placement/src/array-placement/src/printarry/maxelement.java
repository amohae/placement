package printarry;

public class maxelement {

	public static void main(String[] args) {
		int arr[]= {10,50,80,20,70};
		int max=arr[0];
		for(int i=1; i<arr.length; i++) {
			if (arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println(max);

	}

}
