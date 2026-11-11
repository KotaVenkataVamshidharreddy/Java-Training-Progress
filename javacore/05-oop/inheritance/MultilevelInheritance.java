// Q2: Demonstrate multilevel inheritance.
class LivingThing {
    void breathe() {
        System.out.println("Breathing");
    }
}
class Mammal extends LivingThing {
    void feedMilk() {
        System.out.println("Nursing young");
    }
}
public class MultilevelInheritance extends Mammal {
    void wagTail() {
        System.out.println("Tail wagging");
    }
    public static void main(String[] args) {
        var dog = new MultilevelInheritance();
        dog.breathe();
        dog.feedMilk();
        dog.wagTail();
    }
}
