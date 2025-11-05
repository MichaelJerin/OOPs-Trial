package Abstract;

public class AbstactDemo {
    public static void main(String[] args) {

        Payment upi = new UPI();
        upi.pay();

        Payment cash = new Cash();
        cash.pay();
    }
}
