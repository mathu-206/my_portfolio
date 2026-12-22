package String;

public class substring {

	public static void main(String[] args) {
		String s=("Programming");
		System.out.println(s.substring(3));
		System.out.println(s.substring(0,7));
		System.out.println(s.indexOf("ram"));
		
		String p="Java,python,SQL";
		String arr[]=p.split(",");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
