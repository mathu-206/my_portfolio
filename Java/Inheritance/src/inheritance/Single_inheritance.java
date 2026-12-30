
package inheritance;

class Animal { // Superclass

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal { // Subclass

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Single_inheritance {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();
        d.bark(); 
    }
}
