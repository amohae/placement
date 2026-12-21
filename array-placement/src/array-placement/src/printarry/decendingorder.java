package printarry;

public class decendingorder {

	public static void main(String[] args) {
		
		int a[]= {50,20,30,10,40};
		
		int arr[]= {50,10,40,20,30};
		
		for(int i=0;i<arr.length;i--) {
			for(int j=i+1;j<arr.length;j--) {
				if(arr[j]>arr[i]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("decending Order:");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+"");
		}
	 }

	}


