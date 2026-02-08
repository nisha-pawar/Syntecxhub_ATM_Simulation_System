package Basic;


	public class Main {
	    public static void main(String[] args) {
	        Account userAccount = new Account(1234, 5000.00);
	        ATM atm = new ATM(userAccount);
	        atm.start();
	    }
	}


