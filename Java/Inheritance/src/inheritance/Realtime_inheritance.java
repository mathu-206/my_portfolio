package inheritance;
class person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constructor called");
	}
	
}
class Employee extends person{
	int employeeId;
	double salary;
	Employee(String name,int age,int employeeId,double salary){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
		System.out.println("Employee constrctor called");
		
	}
	
}
class Manager extends Employee{
	String department;
	Manager(String name,int age,int employeeId,double salary,String department){
		super(name,age,employeeId,salary);
		System.out.println("Manager constrctor called");
	}
	 
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Employee id:"+employeeId);
		System.out.println("Salary:"+salary);
		System.out.println("Department:"+department);
	}
	
}

public class Realtime_inheritance {

	public static void main(String[] args) {
		Manager m=new Manager("Nadhiya",19,136,50000,"IT");
		m.display();
		

	}

}