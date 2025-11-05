package Abstract;

public class Cash extends Payment{

    @Override
    void pay() {
        System.out.println("Cash");
    }
}
