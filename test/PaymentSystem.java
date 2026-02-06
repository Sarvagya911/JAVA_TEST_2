package test;

abstract class Payment {
    abstract void pay(double amount);
}

class CreditCardPayment extends Payment{

    @Override
    void pay(double amount){
        System.out.println("Payment using credit card: "+ amount);
    }
}

class UPIPayment extends Payment{
    @Override
    void pay(double amount){
        System.out.println("Payment using upi: "+ amount);
    }
}

public class PaymentSystem{
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();

        p1.pay(3700.0);
        p2.pay(54432.0);
    }
}
