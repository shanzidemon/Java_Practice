public class Savings extends Account{
    protected double balance;
    public Savings(String name){
        super(name);
        System.out.println("SA-P");
        super.setData();
    }
    public Savings(String name,double balance){
        
        System.out.println("SA-P2");
        this.balance = balance;
        super.setData();
    }
}