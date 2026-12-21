package printarry;

public class leftroatation {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for (int i=1; i<=k;i++) {// rotation loop
			int first=arr[0];
			for(int j=0;j<n-1;j++) {//shift left rotation
				arr[j]=arr[j+1];
			}
			arr[n-1]=first;//place elements at
		}
		for(int i=0;i<n; i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

}
