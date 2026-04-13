package oop.AbstractClassDesign;

// Abstract class — cannot be instantiated directly
public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    // Abstract method — every subclass MUST implement this
    public abstract double area();
}