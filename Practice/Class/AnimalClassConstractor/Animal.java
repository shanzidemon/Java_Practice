public class Animal{
    String name;
    int leg;
    String color;

    Animal(String name,int leg,String color){
        this.name=name;
        this.leg=leg;
        this.color=color;
    }
    void display(){
        System.out.println("Name is "+name);
        System.out.println("Leg  is "+leg);
        System.out.println("color is "+color);
    }
}