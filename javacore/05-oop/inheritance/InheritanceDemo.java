// Q1: Extend a base class and reuse its fields and methods.
class Animal {
    void eat() {
        System.out.println("Eating");
    }
}
public class InheritanceDemo extends Animal {
    void bark() {
        System.out.println("Barking");
    }
    public static void main(String[] args) {
        InheritanceDemo dog = new InheritanceDemo();
        dog.eat();
        dog.bark();
    }
}
