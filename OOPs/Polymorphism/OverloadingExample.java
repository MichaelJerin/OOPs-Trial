package Polymorphism;

public class OverloadingExample {

    public void name(String firstName, String secondName) {
        System.out.println(firstName + secondName);
    }

    public void name (String firstName) {
        System.out.println(firstName);
    }
}
