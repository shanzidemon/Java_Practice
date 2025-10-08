public class Start{
	public static void main(String[] args){
		/*Savings a = new Savings("1010","Ac1",5000);
		a.deposit(10000);
		a.showInfo();
		a.withdraw(3456);
		a.showInfo();
		a.withdraw(11500);
		
		Overdraft ac2 = new Overdraft("1011","Acod1",15000,50000);
		ac2.withdraw(15000);
		ac2.showInfo();
		ac2.withdraw(35000);
		ac2.showInfo();
		ac2.deposit(35000);
		ac2.showInfo();*/
		
		//Run time Polymorphism
		/*Account sc = new Savings("1012","Acc3",3000);
		Account sc2 = new Overdraft("1013","Acc4",5000,1000);
		
		sc.setAccName("ACC3N");
		sc.showInfo();
		
		sc2.setAccName("ACC4N");
		sc2.showInfo();*/
		
		Customer c = new Customer("Cus1","1");
		Savings sc1 = new Savings("1010","Dream Car",50000);
		Savings sc2 = new Savings("1011","Dream Houese",500000);
		Overdraft od1 = new Overdraft("1012","Credit Card",50000,150000);
		
		c.addAccount(sc1);
		c.addAccount(sc2);
		c.addAccount(od1);
		
		c.showAllAccountDetails();
		
		
	}
}