import java.io.*;

interface Payment{
void makePayment(double amount);
void paymentDetails();
}

class CreditCardPayment implements Payment{
String cardNumber;
String cardHolderName;

CreditCardPayment(String number, String name){
cardNumber = number;
cardHolderName = name;
}

public void makePayment(double amount){
        System.out.println("\nPayment Successful!");
        System.out.println("Payment Mode: Credit Card");
        System.out.println("Amount: Rs. " + amount);
}

public void paymentDetails(){
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Card Holder: " + cardHolderName);
}
}

class UPIPayment implements Payment{
String upiId;
String userName;

UPIPayment(String id, String name){
upiId = id;
userName = name;
}

public void makePayment(double amount){
        System.out.println("\nPayment Successful!");
        System.out.println("Payment Mode: UPI");
        System.out.println("Amount: Rs. " + amount);
}

public void paymentDetails(){
        System.out.println("UPI ID: " + upiId);
        System.out.println("User Name: " + userName);
}
}

class CashPayment implements Payment{
String customerName;
CashPayment(String name){
customerName = name;
}

public void makePayment(double amount)
{
        System.out.println("\nPayment Successful!");
        System.out.println("Payment Mode: Cash");
        System.out.println("Amount: Rs. " + amount);
}

public void paymentDetails(){
        System.out.println("Customer Name: " + customerName);
}
}

 class PaymentMethod{
public static void main(String args[]) throws IOException{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
Payment p;

        System.out.println("Select Payment Method");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Cash");

        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(br.readLine());

        if (choice == 1){
            System.out.print("Enter Card Number: ");
            String number = br.readLine();

            System.out.print("Enter Card Holder Name: ");
            String name = br.readLine();

            p = new CreditCardPayment(number, name);

            System.out.print("Enter Amount: ");
            double amount = Double.parseDouble(br.readLine());

            p.paymentDetails();
            p.makePayment(amount);
}

        else if (choice == 2){
            System.out.print("Enter UPI ID: ");
            String id = br.readLine();

            System.out.print("Enter User Name: ");
            String name = br.readLine();

            p = new UPIPayment(id, name);

            System.out.print("Enter Amount: ");
            double amount = Double.parseDouble(br.readLine());

            p.paymentDetails();
            p.makePayment(amount);
}

        else if (choice == 3){
            System.out.print("Enter Customer Name: ");
            String name = br.readLine();

            p = new CashPayment(name);

            System.out.print("Enter Amount: ");
            double amount = Double.parseDouble(br.readLine());

            p.paymentDetails();
            p.makePayment(amount);
}

        else{
         System.out.println("Invalid Choice!");
}
}
}