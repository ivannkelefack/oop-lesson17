package oop.CombinedUseAdvancedOOP;

public class Main {
    public static void main(String[] args) {
        ElectricCar car = new ElectricCar("Tesla");
        System.out.println(car.describe());
        car.charge();
        System.out.println(car.describe());
    }
}