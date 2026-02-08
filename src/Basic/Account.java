package Basic;

public class Account {
	
	    private int pin;
	    private double balance;

	    public Account(int pin, double balance) {
	        this.pin = pin;
	        this.balance = balance;
	    }

	    public boolean verifyPin(int enteredPin) {
	        return this.pin == enteredPin;
	    }

	    public double getBalance() {
	        return balance;
	    }

	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("₹" + amount + " deposited successfully.");
	        } else {
	            System.out.println("Invalid deposit amount.");
	        }
	    }

	    public void withdraw(double amount) {
	        if (amount > 0 && amount <= balance) {
	            balance -= amount;
	            System.out.println("₹" + amount + " withdrawn successfully.");
	        } else {
	            System.out.println("Insufficient balance or invalid amount.");
	        }
	    }
	}


