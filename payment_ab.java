abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract void processPayment();
}

interface Refundable {
    void refundPayment();
}


class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment of amount: $" + amount);
    }

    @Override
    public void refundPayment() {
        System.out.println("Refunding credit card payment of amount: $" + amount);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        CreditCardPayment creditCardPayment = new CreditCardPayment(150.75);

        creditCardPayment.processPayment();
        creditCardPayment.refundPayment();
    }
}
