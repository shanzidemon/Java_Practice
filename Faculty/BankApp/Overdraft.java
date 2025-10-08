public final class Overdraft extends Account {
	private double limit;
	public Overdraft(){}
	public Overdraft(String accNo,String accName, double balance,double limit){
		super(accNo,accName,balance);
		this.limit = limit;
	}
	public void setLimit(double limit){
		this.limit = limit	;
	}
	public double getLimit(){
		return limit;
	}
	
	public void deposit(double amount){
		if(amount >0){
			balance += amount;
		}
		else{
			System.out.println("Please input correctly");
		}
	}
	public void withdraw(double amount){
		if(balance + limit >= amount){
			balance -= amount;
		}
	}
	public void showInfo(){
		System.out.println("Type: Overdraft");
		System.out.println("Name: " + accName);
		System.out.println("Acc No: " + accNo);
		System.out.println("Balance: " + balance);
		System.out.println("Limit: " + limit);
	}
}