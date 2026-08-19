class BankAccount {

int accountNumber;
String accountHolderName;
double balance;

BankAccount() {
accountNumber = 0;
accountHolderName = "Unknown";
balance = 0;
}
BankAccount(int number, String name, double amount) {
accountNumber = number;
accountHolderName = name;
balance = amount;
}

void deposit(double amount) {
balance = balance + amount;
System.out.println("Deposit: " + amount);
}

void withdraw(double amount) {
if (amount <= balance) {
balance = balance - amount;
System.out.println("Withdraw: " + amount);
}
else {
System.out.println("Insufficient Balance");
}
}
void displayAccount() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println();
}
}

 class BankDetails {
public static void main(String[] args) {

BankAccount a1 = new BankAccount();
BankAccount a2 = new BankAccount(101, "ritik", 30000);

        a1.displayAccount();
        a2.displayAccount();

        a2.deposit(5000);
        a2.withdraw(3000);

        System.out.println("Updated Account:");
        a2.displayAccount();
}
}