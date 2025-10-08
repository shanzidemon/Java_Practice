public class Trip{
    public double distance;
    public double fuelEfficiency;
    public double fuelPrice;
    public Trip(){

    }
    public Trip(double distance,double fuelEfficiency,double fuelPrice){
        this.distance=distance;
        this.fuelEfficiency=fuelEfficiency;
        this.fuelPrice=fuelPrice;
    }

    public void setDistance(double distance){
        this.distance=distance;
    }
    public double getDistance(){
        return distance;
    }
    public void setFuelEfficiency(double fuelEfficiency){
        this.fuelEfficiency=fuelEfficiency;
    }
    public double getFuelEfficiency(){
        return fuelEfficiency;
    }
    public void setFuelPrice(double fuelPrice){
        this.fuelPrice=fuelPrice;
    }
    public double getFuelPrice(){
        return fuelPrice;
    }


     public double calculateFuelCost(){
        return (distance/fuelEfficiency)*fuelPrice;
    }
    public double calculateTravelTime(double averageSpeed){
            return distance/averageSpeed;
    }
    public double calculateCarbonEmissions(double emissionFactor){
        return (distance/fuelEfficiency)*emissionFactor;
    }
    public double splitFuelCost(int passenger){
        return calculateFuelCost()/passenger;
    }
}