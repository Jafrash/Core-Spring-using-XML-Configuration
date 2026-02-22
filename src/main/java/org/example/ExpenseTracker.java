package org.example;

public class ExpenseTracker {
    PaymentService ps;

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }

    //public ExpenseTracker(PaymentService ps) {
      //  this.ps = ps;
    //}

    public ExpenseTracker() {
    }

    public void payeRent(double amount){
        System.out.println("Paying rent of amount: "+amount);
        ps.makePayment(amount);
    }

    public void payElectricityBill(double amount){
        System.out.println("Paying electricity bill of amount: "+amount);
        ps.makePayment(amount);
    }

    public void payGroceryBill(double amount){
        System.out.println("Paying grocery bill of amount: "+amount);
        ps.makePayment(amount);
    }
}
