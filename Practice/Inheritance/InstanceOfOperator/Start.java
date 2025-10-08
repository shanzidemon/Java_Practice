public class Start{
    public static void main(String[]args){
        Person p1=new Person();
        Boys b1=new Boys();
        Student s1=new Student();
        System.out.println(p1 instanceof Person);
        System.out.println(b1 instanceof Boys);
        System.out.println(s1 instanceof Student);
        System.out.println(s1 instanceof Person);
        System.out.println(s1 instanceof Boys);
        System.out.println(p1 instanceof Boys);
    }
}