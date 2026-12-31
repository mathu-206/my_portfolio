package polymorphism;

class Animal{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal{
	void sound() {
		System.out.println("Cat meow");
	}
}
public class Example {

	public static void main(String[] args) {
		Animal a;
		a=new Dog();
		a.sound();
		a=new cat();
		a.sound();

	}

}
