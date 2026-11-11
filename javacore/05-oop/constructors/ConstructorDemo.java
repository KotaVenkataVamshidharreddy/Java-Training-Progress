// Q1: Initialize an object using a constructor.
public class ConstructorDemo {
    String model;
    int year;
    ConstructorDemo(String model, int year) {
        this.model = model;
        this.year = year;
    }
    public static void main(String[] args) {
        ConstructorDemo car = new ConstructorDemo("Civic", 2022);
        System.out.println(car.model + " " + car.year);
    }
}
