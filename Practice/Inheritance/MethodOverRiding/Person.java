public class Person{
    public String name;
    public double age;
    public Person(){}
    public Person(String name,double age){
        this.name=name;
        this.age=age;
    }
    public void display(){
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
        System.out.println("--------------------------------------");
    }
}