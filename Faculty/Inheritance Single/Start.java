import java.util.Scanner;
public class Start{
    public static void main(String[] args){
        Person p = new Person();
        p.setName("Abdullah");
        Person p2 = new Person();
        p2.setName("Mr. Rahman");

        p.showInfo();
        System.out.println("-----------------");
        p2.showInfo();

        Student s1 = new Student();
        s1.setName("Rahim");
        s1.showInfo();

        Student s2 = new Student(1,"Karim","12-12-12","B+","Dhaka");
        s2.showInfo();

        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Id: ");
        int id = sc.nextInt();

        Student s3 = new Student();
        s3.setName(name);
        s3.setId(id);

        s3.showInfo();
        
    }
}