package inheritance;

class Animal{
	void eat() {
		System.out.println("Animal eats");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog bark");
		
	}
}
class Cat extends Dog{
	void meow() {
		System.out.println("Cat meow");
	}
}	
class Puppy extends Dog{
	void weep() {
		System.out.println("Puppy weep");
	}
}
public class Hybird_inheritance {

	public static void main(String[] args) {
		Puppy p1=new Puppy();
		p1.eat();
		p1.bark();
		Cat c1=new Cat();
		c1.meow();
		c1.eat();
		
		
	}

}
