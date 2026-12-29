package Oops;

class student{
	private int rollno;
	private String name;
	public void setData(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No:"+rollno);
		System.out.println("Name:"+name);
	}
}

public class set_data {

	public static void main(String[] args) {
		student s=new student();
		s.setData(101,"Mathu");
		s.display();

	}

}
