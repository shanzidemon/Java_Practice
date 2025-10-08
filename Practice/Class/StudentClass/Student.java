public class Student{
    String name;
    int age;
    Student(String a,int b){
        name=a;
        age=b;
    }
    void display(){
        System.out.println("Name is "+name+" and age is "+age);
    }
}