public class Car{
    private String model;
    private String color;

    public Car(String model,String color){
        this.model=model;
        this.color=color;
    }
    public Car(String model){
        this.model=model;
        this.color="Unknown";
    }
    public String toString(){
        return "Model is: "+model+"Color: "+color;
    }
}