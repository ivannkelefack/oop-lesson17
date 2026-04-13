package oop.CombinedUseAdvancedOOP;

public abstract class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public abstract String describe();
}
