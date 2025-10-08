public final class Savings extends Account {
	
	public Savings(){}
	public Savings(String accNo,String accName, double balance){
		super(accNo,accName,balance);
	}
	public void showInfo(){
		System.out.println("Type: Savings");
		System.out.println("Name: " + accName);
		System.out.println("Acc No: " + accNo);
		System.out.println("Balance: " + balance);
	}
	public void withdraw(double amount){
		if(balance - 500 >= amount){
			balance -= amount;
		}
		else{
			System.out.println("Insufficient Balance");
		}
		
	}
	public void deposit(double amount){
		if(amount >0){
			balance += amount;
		}
		else{
			System.out.println("Please input correctly");
		}
	}
}