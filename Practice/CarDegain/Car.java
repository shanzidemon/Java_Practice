public abstract class Car{
    private String Wheal;
    private String sound;
    private String power;
    Car(String Wheal,String sound,String power){
        this.Wheal=Wheal;
        this.sound=sound;
        this.power=power;
    void diplay(){
        System.out.println("Number of wheal is "+wheal+" type of sound is "+sound+" and the lastly power is "+power);
    }
    }
    
}