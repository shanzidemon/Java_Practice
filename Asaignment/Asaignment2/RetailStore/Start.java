public class Start{
    public static void main(String[]args){
        RetailsStore s1=new RetailsStore(10000,5000,2000);
        System.out.println("Gross Profit "+s1.calculateGrossProfit());
        System.out.println("Net Profit "+s1.calculateNetProfit());
        System.out.println("Profit Margin "+s1.calculateProfitMargin()+"%");
        System.out.println("Monthly sale "+s1.estimateMonthlySales(20));
    }
}