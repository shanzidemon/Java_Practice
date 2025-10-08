public class Department {

    private int id;
    private String name;
    
    private Student[] students;
    private int studentCount;

    public Department(){
        students = new Student[10];
    }
    public Department (int id, String name){
        this.id = id;
        this.name = name;
        students = new Student[10];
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

    //array setter method
    public void addStudent(Student s){
        students[0] = s;
    }

    public void showInfo(){
        System.out.println("Department Info");
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
    }
}