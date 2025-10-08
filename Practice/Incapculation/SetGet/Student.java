public class Student{
    private String name;
    private int rollNo;
    private double marks;
    public Student(String name,int rollNo,double marks){
        this.name=name;
        this.rollNo=rollNo;
        this.marks=marks;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setRollNo(int rollNo){
        this.rollNo=rollNo;
    }
    public int getrollNo(){
        return rollNo;
    }
    public void setMarks(double marks){
        this.marks=marks;
    }
    public double getMarks(){
        return marks;
    }
    public String toString(){
        return "Name is: "+name+",Roll no: "+rollNo+" Marks is: "+marks;
    }
}
