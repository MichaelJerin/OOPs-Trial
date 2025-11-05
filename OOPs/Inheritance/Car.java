package Inheritance;

public class Car extends Vehicle {

    @Override
    public void transportWay() {
        System.out.println("It's a RoadWay transport");
    }

    public void wheels() {
        System.out.println("Car have four Wheels");
    }

}
