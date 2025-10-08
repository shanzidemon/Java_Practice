public class Student extends Person{
    public double number=5;
    void display1(){
        System.out.println("Number is "+number);
    }
    void display2(){
        System.out.println("Super Number is "+super.number);
    }
}
