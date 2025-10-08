public class SavingsAccount extends Account{
	private double minBalance;
	public SavingsAccount(){
		//super();// parents default constructor bcz there is no param
		super("","",5000);// parents 3 param cons
		System.out.println("Savings Default");
		
	}
	public SavingsAccount(String name, String accNo,double balance,double minBalance ){
		super(name,accNo,balance);
		this.minBalance = minBalance;
		System.out.println("Savings Param");

	}
	public void withdraw(double amount){
		if(balance-amount >= minBalance){
			balance -= amount;
		}
		else 
			System.out.println("Min balance not maintained");
		
	}
}