package oop.AbstractClassDesign;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println(circle.name + " area: " + circle.area());
        System.out.println(rectangle.name + " area: " + rectangle.area());
    }
}