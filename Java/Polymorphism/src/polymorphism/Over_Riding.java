package polymorphism;

class Animal1{
	void sound() {
		System.out.println("Animal1 make sound");
	}
}
class Dog1 extends Animal1{
	@Override  // inherits the parent class
	void sound() {
		System.out.println("Dog1 barks");
	}
}
class Cat extends Animal1{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}

public class Over_Riding {

	public static void main(String[] args) {
	 Dog d=new Dog();
	 d.sound();
	 Cat c=new Cat();
	 c.sound();
		
	}

}
