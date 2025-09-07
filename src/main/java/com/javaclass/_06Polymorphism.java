package com.javaclass;

public class _06Polymorphism {
// Polymorphism is the mechanism that allows a subclass to be
// referenced by a super type.

// With all subclasses being treated as the superclass type,
// an application can handle calls to subclasses more uniformly.

// In the example below the CreditCardPayment and PayPalPayment classes
// both extend the Payment class.
}

class Payment {
    void pay(double amount){};
}

class CreditCardPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using credit card.");
    }
}

class PayPalPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using PayPal.");
    }
}

// The with polymorphism, logic of the CheckOutApp class only needs
// to change the payment type to switch between payment methods.

class CheckOutApp{
    public static void main(String[] args) {
        CheckOutApp checkOut = new CheckOutApp();
        Payment payment = new PayPalPayment();
        checkOut.makePayment(payment);

    }

 // Without polymorphism we would need 2 makePayment methods.
 // One with a credit card parameter and one with a paypal parameter
    void makePayment(Payment payment){
        payment.pay(49.99);
    }
}