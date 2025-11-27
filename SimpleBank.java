import java.util.Scanner;

class Account {
    long accountNumber;
    String name;
    double balance;

    Account(long accountNumber, String name) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = 0;
    }

    void deposit(double amount) {
        balance += amount;
    }

    boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }
}

public class SimpleBank {

    static Account[] accounts = new Account[100];
    static int index = 0;
    static long nextAcc = 1001;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            menu();
            System.out.print("Choose: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    Account a = new Account(nextAcc++, name);
                    accounts[index++] = a;
                    System.out.println("Account created. Number: " + a.accountNumber);
                    break;

                case "2":
                    System.out.print("Account number: ");
                    long dAcc = Long.parseLong(sc.nextLine());
                    Account d = find(dAcc);
                    if (d == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.print("Amount: ");
                    double damt = Double.parseDouble(sc.nextLine());
                    d.deposit(damt);
                    System.out.println("Balance: " + d.balance);
                    break;

                case "3":
                    System.out.print("Account number: ");
                    long wAcc = Long.parseLong(sc.nextLine());
                    Account w = find(wAcc);
                    if (w == null) {
                        System.out.println("Account not found.");
                        break;
                    }
                    System.out.print("Amount: ");
                    double wamt = Double.parseDouble(sc.nextLine());
                    if (w.withdraw(wamt))
                        System.out.println("Balance: " + w.balance);
                    else
                        System.out.println("Insufficient funds.");
                    break;

                case "4":
                    System.out.print("From account: ");
                    long f = Long.parseLong(sc.nextLine());
                    System.out.print("To account: ");
                    long t = Long.parseLong(sc.nextLine());
                    System.out.print("Amount: ");
                    double amt = Double.parseDouble(sc.nextLine());

                    Account fa = find(f);
                    Account ta = find(t);

                    if (fa == null || ta == null) {
                        System.out.println("Invalid account.");
                        break;
                    }

                    if (fa.withdraw(amt)) {
                        ta.deposit(amt);
                        System.out.println("Transfer successful.");
                    } else {
                        System.out.println("Insufficient funds.");
                    }
                    break;

                case "5":
                    System.out.print("Account number: ");
                    long bAcc = Long.parseLong(sc.nextLine());
                    Account ba = find(bAcc);
                    if (ba == null)
                        System.out.println("Account not found.");
                    else
                        System.out.println("Balance: " + ba.balance);
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }

        System.out.println("Goodbye.");
        sc.close();
    }

    static void menu() {
        System.out.println("1) Create account");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) Transfer");
        System.out.println("5) Check balance");
        System.out.println("0) Exit");
    }

    static Account find(long acc) {
        for (int i = 0; i < index; i++) {
            if (accounts[i].accountNumber == acc) return accounts[i];
        }
        return null;
    }
    
}