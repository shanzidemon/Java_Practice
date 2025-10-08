public class Person{
    private String name;
    private double age;
    public Person(){}
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setAge(double age){
        this.age=age;
    }
    public double getAge(){
        return age;
    }
    public void diplay(){
        System.out.println("Name is "+getName());
        System.out.println("Age is "+getAge());
    }
}  