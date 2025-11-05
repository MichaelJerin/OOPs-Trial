package Polymorphism;

public class PolymorphismDemo {
    public static void main(String[] args) {

        OverloadingExample overloadingExample = new OverloadingExample();
        overloadingExample.name("Mikey");
        overloadingExample.name("Mikey", "Jack");

        OverloadingExample overridingExample = new OverridingExample();
        overridingExample.name("Mikey");
    }
}
