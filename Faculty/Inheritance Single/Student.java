public class Student extends Person{
    private float cgpa;

    public Student(){}
    public Student(int id, String name, String dob, String bg, String address){
        this.id = id; // as id is protected in parent
        this.name = name; // as name is protected in parent
        setDob(dob);
        setBg(bg);
        setAddress(address);
    }


    // No traditional setter method of Cgpa as its calculated
    public void calculateCgpa(){
        //
        //
        //
    }
    public float getCgpa(){
        return cgpa;
    }
    public void showInfo(){
        System.out.println("--------Calling from Student----------");
        // System.out.println("Name: " + name); //as name is protected
        // System.out.println("Id: " + id);
        // System.out.println("Dob: " + getDob()); //as dob is private
        // System.out.println("Blood Grp: " + getBg());
        // System.out.println("Address: " + getAddress());
        super.showInfo();
        System.out.println("Cgpa: "+ cgpa);
    }
}