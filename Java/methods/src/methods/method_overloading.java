package methods;

public class method_overloading {// same class name same method name
   static int add (int a,int b) {
	   return a+b;
   }
	static String add(String s) {
		return s;
	
	  
   }
    static int add(int a,int b,int c) {
    	return a+b+c;
    }
	public static void main(String[] args) {
		System.out.println(add(10,20,30));
		System.out.println(add(10,20));
		System.out.println("Hello");
	}
}	