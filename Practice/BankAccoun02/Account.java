public abstract class Account implements iBanking{
    protected String accountNo;
    protected String accountName;
    protected double balance;
    public Account(){}
    public Account(String accountno,String accountName,double balance){
        this.accountNo=accountNo;
        this.accountName=accountName;
        this.balance=balance;
    }
    public void setAccountNo(String accountNo){
        this.accountNo=accountNo;
    }
    public String getAccountNo(){
        return accountName;
    }

    public void setAccountName(String accountName){
        this.accountName=accountName;
    }
    public String getAccountName(){
        return accountName;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
    public double getBalance(){
        return balance;
    }
} 