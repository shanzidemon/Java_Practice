public class Teacher extends Person{

    private double salary;
    private String highestDegree;

    public Teacher(){}
    //public Teacher(){}
    public void setSalary(double salary){
        if(salary <0){
            salary = 0;
            System.out.println("Salary can't be negative");
        }
        else{
            this.salary = salary;
        }
    }
    public double getSalary(){
        return salary;
    }

    public void showInfo(){
        super.showInfo();
        System.out.println("Salary: " + salary);
    }
}