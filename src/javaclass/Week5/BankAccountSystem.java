package javaclass.Week5;

public class BankAccountSystem {

        // BankAccount class following OOP principles
        static class BankAccount {
            // Private attributes (Encapsulation)
            private String accountNumber;
            private String accountHolderName;
            private double balance;

            // Constructor
            public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
                this.accountNumber = accountNumber;
                this.accountHolderName = accountHolderName;
                this.balance = initialBalance;
            }

            public void deposit(double amount) {
                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposited: $" + amount);
                } else {
                    System.out.println("Deposit amount must be positive.");
                }
            }
            public void withdraw(double amount) {
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdrawn: $" + amount);
                } else {
                    System.out.println("Insufficient balance.");
                }
            }
            public void displayAccountDetails() {
                System.out.println("=== Account Information ===");
                System.out.println("Account Number   : " + accountNumber);
                System.out.println("Account Holder   : " + accountHolderName);
                System.out.println("Current Balance  : $" + balance);
            }

            public double getBalance() {
                return balance;
            }
        }

        // Main method to simulate the system
        public static void main(String[] args) {
            // Creating object using constructor
            BankAccount account = new BankAccount("123456", "Shriya Ojha", 1000.00);
            account.deposit(500.00);
            account.withdraw(200.00);
            account.withdraw(1500.00);
            account.displayAccountDetails();
        }
    }
