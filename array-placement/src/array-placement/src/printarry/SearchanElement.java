package printarry;

public class SearchanElement {

	public static void main(String[] args) {
		int arr[]= {10,20,40,30,60};
		int search =30;
		int found=0;
		for (int i=0;i<arr.length;i++) {
			if (arr[i]==search) {
				found=1;
				break;
			}
		}
		if(found==1) {
			System.out.println("element found");
		}
		else {
			System.out.println("element not found");
			
		}

	}

}
