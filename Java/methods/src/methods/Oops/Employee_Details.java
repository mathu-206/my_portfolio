package Oops;

class Employee {
    private int empid;
    private String name;
    private double salary;

    public void setData(int e, String n, double s) {
        this.empid = e;
        this.name = n;
        this.salary = s;
    }

    public int getempid() {
        return empid;
    }

    public String getname() {
        return name;
    }

    public double getsalary() {
        return salary;
    }
}

public class Employee_Details {

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.setData(102, "Mathu", 10000);

        System.out.println("Emp ID: " + e1.getempid());
        System.out.println("Name: " + e1.getname());
        System.out.println("Salary: " + e1.getsalary());
    }
}