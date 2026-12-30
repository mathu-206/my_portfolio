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
public class Hierachy_inheritance {

	public static void main(String[] args) {
		Dog d1=new Dog();
		d1.eat();
		d1.bark();
		Cat c1=new Cat();
		c1.eat();
		c1.meow();
		

	}

}
