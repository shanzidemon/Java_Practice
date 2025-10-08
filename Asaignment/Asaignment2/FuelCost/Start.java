public class Start{
    public static void main(String[]args){
        Trip c1=new Trip(150,50,150);
        System.out.println("Fuel Cost "+c1.calculateFuelCost());
        System.out.println("Travel Time "+c1.calculateTravelTime(60));
        System.out.println("Carbon Emissions "+c1.calculateCarbonEmissions(2.3));
        System.out.println("Split Fuel Cost "+c1.splitFuelCost(40));
        
    }
}