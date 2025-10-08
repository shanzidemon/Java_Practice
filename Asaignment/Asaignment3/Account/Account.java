public class Account{
    private String  accountHolderName;
    private String accountNumber;
    private double balance;
    public Account(){};
    public Account(String accountHolderName,String accountNumber){
        this.accountHolderName=accountHolderName;
        this.accountNumber=accountNumber;
       }
        public Account(){};
}  
public double Deposit(double ammount){
     println( ammount" Deposit Suscessfull");
     return balance+=ammount;
}