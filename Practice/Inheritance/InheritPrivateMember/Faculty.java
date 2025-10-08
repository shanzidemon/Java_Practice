public class Faculty extends Person{
    //have setter and getter method of Person;
    private String qualification;
    public Faculty(){}
    public void setQualification(String qualification){
        this.qualification=qualification;
    }
    public String getQualification(){
        return qualification;
    }
    public void display2(){
        diplay();
        System.out.println("Qualification is "+getQualification());
    }
}