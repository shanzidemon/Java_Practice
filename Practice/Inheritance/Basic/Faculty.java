public class Faculty extends Person{
    String qualification;
    public Faculty(){}
    
    public void display2(){
        display1();
        System.out.println("Qualification is "+qualification);
    }
    public double summaation(int a, int b){
        return a+b;
    }
}