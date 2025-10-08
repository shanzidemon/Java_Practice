public abstract class Account{
private String accountHoldername;
private String accountNumber;
private double balance;

public Account(){}
public Account(String accountHoldername,String accountHoldername,double balance){
    this.accountHoldername=accountHoldername;
    this.accountNumber=accountNumber;
    this.balance=balance;
}
public void setAccountHolderName(String accountHoldername){
    this.accountHoldername=accountHoldername;
}
public String getAccountHolderName(){
    return accountHoldername;
}


}