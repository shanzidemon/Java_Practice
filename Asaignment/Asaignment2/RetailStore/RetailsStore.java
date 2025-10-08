public class RetailsStore{
    public double dailySales;
    public double costOfGoodSold;
    public double operatingExpense;
    public RetailsStore(){

    }
    public RetailsStore(double dailySales,double costOfGoodSold,double operatingExpense){
        this.dailySales=dailySales;
        this.costOfGoodSold=costOfGoodSold;
        this.operatingExpense=operatingExpense;
    }
    public void setDailySales(double dailySales){
        this.dailySales=dailySales;
    }
    public double getDailySales(){
        return dailySales;
    }
    public void setCostOfGoodSold(double costOfGoodSold){
        this.costOfGoodSold=costOfGoodSold;

    }
    public double getCostOfGoodSold(){
        return costOfGoodSold;
    }
    public void setOperatingExpense(double operatingExpense){
        this.operatingExpense=operatingExpense;
    }
    public double getOperatingExpense(){
        return operatingExpense;
    }
    public double calculateGrossProfit(){
            return dailySales-costOfGoodSold;
    }
    public double calculateNetProfit(){
            return calculateGrossProfit()-operatingExpense;
    }
    public double calculateProfitMargin(){
        return (calculateNetProfit()/dailySales)*100;
    }
    public double estimateMonthlySales(int days){
        return dailySales*days;
    }
}