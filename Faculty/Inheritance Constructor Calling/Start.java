public class Start{
	public static void main(String[] args){
		
		Account a1 = new Account();
		String str= "ASDF";
		String str2 = new String("ASDF");
		System.out.println(a1.toString());
		
		System.out.println(str.toString());
		
		SavingsAccount s1 = new SavingsAccount();
		SavingsAccount s2 = new SavingsAccount("ABC","123445",5000,500);
		
		s2.withdraw(5000);
		s2.showInfo();
		
		/*Account a1 = new Account("ABC","12345",10000);
		a1.showInfo();
		a1.deposit(3000);
		a1.showInfo();
		a1.withdraw(9000);
		a1.deposit(5000);
		a1.withdraw(15000);
		a1.showInfo();
		a1.deposit(3000);
		a1.calculateInterest(.1,6);
		a1.showInfo();
		a1.deposit(5000);
		a1.calculateInterest(.11,6);
		a1.showInfo();*/
	}
}

