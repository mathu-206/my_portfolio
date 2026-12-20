package twodarray;

public class diagonal {

	public static void main(String[] args) {
		int sum=0;
	
    int a[][]= {{1,2,3},{3,4,5},{5,6,7}};
    
     for(int i=0;i<3;i++) {
    	 sum=sum+a[i][i];
     }
    	 System.out.println("diagonalsum="+sum);
	   
        
	}
}
   

