public class Student extends Person{
    public double cgpa;
    public Student(){}
    public Student(String name,double age,double cgpa){
        this.name=name;
        this.age=age;
        this.cgpa=cgpa;
    }
    @Override
    public void display(){
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
        System.out.println("Cgpa is "+cgpa);
    }
}   