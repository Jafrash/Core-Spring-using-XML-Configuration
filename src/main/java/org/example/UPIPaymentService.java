package org.example;

public class UPIPaymentService implements PaymentService{

    public UPIPaymentService() {

    }



    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment of amount: "+amount+" using UPI");
    }






}
