public class Student{
    public String name;
    public String id;
    static String universityName="AIUB";
    public Student(String name,String id,double fees){
        this.name=name;
        this.id=id;
    }
    void display(){
        System.out.println("Name is "+name);
        System.out.println("Id is "+id);
        System.out.println("University is "+universityName);
    
    }

}