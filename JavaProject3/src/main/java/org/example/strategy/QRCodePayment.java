package org.example.strategy;

public class QRCodePayment implements PaymentStrategy {
    private String qrCode;

    public QRCodePayment(String qrCode) {
        this.qrCode = qrCode;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплачено по QR-коду " + qrCode + " на сумму: $" + amount);
    }
}
