package javawork;

class Bankacc {
	private double balance;
	public Bankacc(double initialBalance) {
		balance = initialBalance;
	}
	public void Diposit(double amount) {
		balance += amount;
	}
	public void withdraw(double amount) {
		balance -= amount;
	}
	public double getbalance() {
		return balance;
	}

	public static void main(String[] args) {
		Bankacc myAccount = new Bankacc(2000.0);
		myAccount.Diposit(500.00);
		myAccount.withdraw(200.00);
		System.out.println("My balance is " + myAccount.getbalance());
		// TODO Auto-generated method stub

	}

}
/*Create a class called BankAccount that has a private instance variable balance (a double).
 *  Add a constructor that takes one parameter to initialize this instance variable.
 *   Then, add two methods to deposit and withdraw money from a BankAccount object,
 *    updating the balance accordingly.
 *     Also, add a getter method to retrieve the current balance of a BankAccount object.*/
 