package inheritance;

class Dad{
	int money=2000;
	void showMoney() {
		System.out.println("Dad has Rs:"+money);
	}
	
}
class Son extends Dad{
	void useMoney() {
		System.out.println("Son is using the money");
	}
}
public class Single_inheritance_1 {

	public static void main(String[] args) {
	   Son s=new Son();
	   s.showMoney();
	   s.useMoney();
	}

}
