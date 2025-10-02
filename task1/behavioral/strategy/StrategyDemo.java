package com.task1.behavioral.strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        service.setPaymentStrategy(new CreditCardStrategy("1234-5678-9999-0000", "Haard"));
        service.checkout(250.75);

        service.setPaymentStrategy(new UPIStrategy("haard@upi"));
        service.checkout(120.50);
    }
}
