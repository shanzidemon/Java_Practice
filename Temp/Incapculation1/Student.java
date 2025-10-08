public class Student{
    private String name;
    private int age;
    private String studentId;
    
    Student(String name,int age,String studentId){
        this.name=name;
        this.age=age;
        this.studentId=studentId;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }
    public void setStudentID(String studentId){
        this.studentId=studentId;
    }
    public String getStudentId(){
        return studentId;
    }
    public String toString(){
        return "name "+name+" age is "+age+" Student id is "+studentId;
}
}