public class Employee extends Student{
    public int salary;
    public Employee(double salary){
        this.salary=salary;
    }
    public double doubleSalary(){
        return salary*2;
    }
    void display2 (){
        display();
        System.out.println("Salary is "+salary);
    }
}