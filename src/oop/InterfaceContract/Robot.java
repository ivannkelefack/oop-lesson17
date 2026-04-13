package oop.InterfaceContract;

public class Robot implements Movable {
    private String name;
    private int position;

    public Robot(String name) {
        this.name = name;
        this.position = 0;
    }

    @Override
    public void moveUp() {
        position++;
        System.out.println(name + " moves up. Position: " + position);
    }

    @Override
    public void moveDown() {
        position--;
        System.out.println(name + " moves down. Position: " + position);
    }
}
