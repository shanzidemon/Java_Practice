public class Customer{
	private String name;
	private String id;
	
	private Account[] accounts;
	private int noOfAccount;
	
	public Customer(){
		accounts = new Account[5];
	}
	public Customer(String name, String id){
		accounts = new Account[5];
		this.name = name;
		this.id = id;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return name;
	}
	public void setId(String id){
		this.id = id;
	}
	public String getId(){
		return id;
	}
	//setter method for one to many association
	public void addAccount(Account a){
		if(noOfAccount < 5){
			accounts[noOfAccount] = a;
			noOfAccount++;
		}
	}
	//get method for arr
	public Account[] getAccounts(){
		return this.accounts;
	}
	public Account getAccount(String accNo){
		for(int i=0;i<noOfAccount;i++){
			Account temp = accounts[i];
			if(accNo.equals(temp.getAccNo())){
				return temp;
			}
		}
		return null;
	}
	public void showAllAccountDetails(){
		
		for(int i=0;i<noOfAccount;i++){
			Account temp = accounts[i];
			temp.showInfo();
		}
	}
}