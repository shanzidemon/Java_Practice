public class Account{
	
	protected String name;
	protected String accNo;
	protected double balance;
	
	public Account(){
	 System.out.println("Account Default");
	}
	public Account(String name, String accNo, double balance){
		System.out.println("Account 3 Param");
		this.name = name;
		this.accNo = accNo;
		this.balance = balance;
		
	}
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return name;
	}
	public void setAccNo(String accNo){
		this.accNo = accNo;
	}
	public String getAccNo(){
		return accNo;
	}
	public void setBalance(double balance){
		this.balance = balance;
	}
	public double getBalance(){
		return balance;
	}
	public void deposit(double amount){
		this.balance += amount;
		
	}
	public void withdraw(double amount){
		if(amount <= balance){
			balance -= amount;
		}
		else{
			System.out.println("Insufficient Balance");
		}
		
	}
	public void calculateInterest(double interestRate,int month){
		double totalInterest = balance * interestRate;
		double monthlyInterest = totalInterest/12;
		this.balance += monthlyInterest*month;
	}
	public void showInfo(){
		
		System.out.println("Name: " + name);
		System.out.println("No: " + accNo);
		System.out.println("Balance: " + balance);
	}
	
	
}