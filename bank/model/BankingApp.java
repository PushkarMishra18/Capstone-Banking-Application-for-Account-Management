package bank.app;

import bank.model.Account;
import java.util.*;

public class BankingApp {
    Scanner sc = new Scanner(System.in);
    Account[] accounts = new Account[50];
    int count = 0, nextAcc = 1001;

    private Account find(int accNo) {
        for (int i = 0; i < count; i++)
            if (accounts[i].accountNumber == accNo) return accounts[i];
        return null;
    }

    public void menu() {
        while (true) {
            System.out.println("\n===== BANKING APPLICATION =====");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Account Details");
            System.out.println("5. Update Contact Details");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Initial Amount: ");
                double bal = sc.nextDouble(); sc.nextLine();
                System.out.print("Enter Email: ");
                String email = sc.nextLine();
                System.out.print("Enter Phone: ");
                String phone = sc.nextLine();
                accounts[count++] = new Account(nextAcc, name, bal, email, phone);
                System.out.println("Account Created Successfully! Account Number: " + nextAcc);
                nextAcc++;
            }
            else if (ch == 2) {
                System.out.print("Enter Account Number: ");
                int no = sc.nextInt();
                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();
                Account a = find(no);
                if (a != null) a.deposit(amt);
                else System.out.println("Account Not Found!");
            }
            else if (ch == 3) {
                System.out.print("Enter Account Number: ");
                int no = sc.nextInt();
                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();
                Account a = find(no);
                if (a != null) a.withdraw(amt);
                else System.out.println("Account Not Found!");
            }
            else if (ch == 4) {
                System.out.print("Enter Account Number: ");
                int no = sc.nextInt(); sc.nextLine();
                Account a = find(no);
                if (a != null) a.showDetails();
                else System.out.println("Account Not Found!");
            }
            else if (ch == 5) {
                System.out.print("Enter Account Number: ");
                int no = sc.nextInt(); sc.nextLine();
                Account a = find(no);
                if (a != null) {
                    System.out.print("New Email: ");
                    String email = sc.nextLine();
                    System.out.print("New Phone: ");
                    String phone = sc.nextLine();
                    a.updateContact(email, phone);
                    System.out.println("Contact Updated Successfully!");
                } else System.out.println("Account Not Found!");
            }
            else if (ch == 6) {
                System.out.println("Thank you for using the Banking Application!");
                break;
            }
            else System.out.println("Invalid Choice!");
        }
    }
}
