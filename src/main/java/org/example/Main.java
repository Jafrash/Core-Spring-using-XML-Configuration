package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        /*
        Object obj = context.getBean("helloService");
        HelloService service = (HelloService)obj;
        service.sayHello();

         */

        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the payment method : 1 for UPI, 2 for Debit Card ");
        int choice=scanner.nextInt();
        ExpenseTracker expenseTracker=(ExpenseTracker)context.getBean("expenseTracker",ExpenseTracker.class);
        PaymentService ps =null;
        switch(choice){
            case 1:
                ps=(PaymentService)context.getBean("upi",PaymentService.class);
                break;
            case 2:
                ps=(PaymentService)context.getBean("debitCard",PaymentService.class);
                break;
            default:
                System.out.println("Invalid choice. Defaulting to UPI.");
                ps=(PaymentService)context.getBean("upi",PaymentService.class);
        }

        expenseTracker.setPs(ps);

        expenseTracker.payeRent(5000);
        expenseTracker.payElectricityBill(2000);
        expenseTracker.payGroceryBill(3000);
    }
}