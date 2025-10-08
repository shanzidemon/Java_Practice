public class Student{
   public String name;
   public String id;
   public double cgpa;
    static String University="AIUB";


    Student (String name,String id,double cgpa){
        this.name=name;
        this.id=id;
        this.cgpa=cgpa;
    }
    public void displayInfo(){
        System.out.println("Student name is "+name+" Student id is "+id+" Student Cgpa is "+cgpa+" Student University name is "+University);
    }

}