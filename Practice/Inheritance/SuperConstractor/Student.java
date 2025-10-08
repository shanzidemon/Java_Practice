public class Student extends Person{
    public double cgpa;
    public Student(String name,double age,double cgpa){
        super(name,age);
        this.cgpa=cgpa;
    }
    @Override
    public void display(){
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
        System.out.println("Cgpa is"+cgpa);

    }
    public void showinfo(){
        System.out.println("This is information :");
        System.out.println("Name is "+name);
        System.out.println("Age is "+age);
        System.out.println("Cgpa is"+cgpa);
    }
}