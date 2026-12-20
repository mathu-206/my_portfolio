package Array;

public class right_rotation {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for(int i=1; i<=k; i++) {
			int first=arr[0];
			for(int j=0; i<n-1;j++) {
				arr[i]=arr[i+1];
			}
			arr[n-1]=last;
				
		}
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]+" ");
		}

	}

}
