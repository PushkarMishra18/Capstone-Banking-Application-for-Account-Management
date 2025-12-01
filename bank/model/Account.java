package bank.model;

public class Account {
    public int accountNumber;
    public String name;
    public double balance;
    public String email;
    public String phone;

    public Account(int accNo, String name, double balance, String email, String phone) {
        this.accountNumber = accNo;
        this.name = name;
        this.balance = balance;
        this.email = email;
        this.phone = phone;
    }

    public void deposit(double amt) {
        if (amt > 0) balance += amt;
        else System.out.println("Invalid Amount!");
    }

    public void withdraw(double amt) {
        if (amt > 0 && amt <= balance) balance -= amt;
        else System.out.println("Invalid Amount or Low Balance!");
    }

    public void showDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Name       : " + name);
        System.out.println("Balance    : " + balance);
        System.out.println("Email      : " + email);
        System.out.println("Phone      : " + phone);
        System.out.println("------------------------");
    }

    public void updateContact(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }
}
