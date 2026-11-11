// Demonstrates inheritance with a Method Override Demo example.
public class MethodOverrideDemo {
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
