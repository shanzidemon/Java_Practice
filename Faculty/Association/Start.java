public class Start{

    public static void main(String[] args){

        Student s1 = new Student(1,"S1");
        Department d1 = new Department(1,"CS");
        s1.setName("Student 1");
        s1.setDepartment(d1);
        
        System.out.println(s1.getName());
        System.out.println(s1);
        System.out.println(d1);
        System.out.println(s1.getDepartment().getName());
        System.out.println(s1.getDepartment());

        s1.showInfo();
    }
}