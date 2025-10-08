public abstract class Account implements IBanking{
	protected  String accNo;
	protected  String accName;
	protected double balance;
	
	public Account(){}
	public Account(String accNo,String accName, double balance){
		this.accNo = accNo;
		this.accName = accName;
		this.balance = balance;
	}
	public void setAccNo(String accNo){
		this.accNo = accNo;
	}
	public String getAccNo(){
		return accNo;
	}
	public void setAccName(String accName){
		System.out.println("--From Acc Class--");
		this.accName = accName;
	}
	public String getAccName(){
		return accName;
	}
	public void setBalance(double balance){
		this.balance = balance;
	}
	public double getBalance(){
		return balance;
	}
}