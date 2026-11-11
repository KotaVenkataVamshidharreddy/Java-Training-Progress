// Demonstrates inheritance with a Inheritance Hierarchy example.
public class InheritanceHierarchy {
    static class Animal {
        void makeSound() {
            System.out.println("Animal sound");
        }
    }
    static class Dog extends Animal {
        @Override
        void makeSound() {
            System.out.println("Woof");
        }
    }
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();
    }
}
