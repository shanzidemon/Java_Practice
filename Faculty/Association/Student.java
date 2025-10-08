public class Student {
    private int id;
    private String name;
    private float cgpa;
    private Department dept;

    public Student(){}
    public Student(int id, String name){
        this.id = id;
        this.name = name;
    }
    public Student(int id, String name, Department dept){
        this.id = id;
        this.name = name;
        this.dept = dept;
    }
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public float getCgpa(){
        return cgpa;
    }
    public void calculateCgpa(){
        //
    }
    public void setDepartment(Department dept){
        this.dept = dept;
    }
    public Department getDepartment(){
        return dept;
    }
    public void showInfo(){
       System.out.println("Name: " + name); 
       System.out.println("Id: " + id);
       System.out.println("Cgpa: " + cgpa);
       dept.showInfo();

    }

}