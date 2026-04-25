// Abstract class
abstract class Payment {

    // Abstract method
    abstract void pay(double amount);
}

// Credit Card Payment
class CreditCardPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card.");
    }
}

// UPI Payment
class UPIPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}

// Net Banking Payment
class NetBankingPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Net Banking.");
    }
}

// Main Class
public class PaymentMain {
    public static void main(String[] args) {

        // Runtime Polymorphism
        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();
        Payment p3 = new NetBankingPayment();

        p1.pay(2000);
        p2.pay(1500);
        p3.pay(5000);
    }
}
