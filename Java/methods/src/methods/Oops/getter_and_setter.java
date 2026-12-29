package Oops;

class Getsetstudent1 {
	private int age;
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	
}

public class getter_and_setter {

	public static void main(String[] args) {
		Getsetstudent1  s =new Getsetstudent1 ();
		s.setAge(18);
		System.out.println(s.getAge());
	}

}
