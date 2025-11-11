class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    BankAccount(String holder, int accNo, double bal) {
        accountHolder = holder;
        accountNumber = accNo;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient balance!");
    }

    void displayInfo() {
        System.out.println(accountHolder + " (" + accountNumber + ") - Balance: " + balance);
    }
}

public class LabExercise11 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Alice", 1001, 5000);
        acc.deposit(2000);
        acc.withdraw(1000);
        acc.displayInfo();
    }
}