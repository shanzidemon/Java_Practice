public class Student{
	String name; //instance variable
	String id;
	float cgpa;
	public Student(){
		//default constructor
		System.out.println("Default Constructor called");
		id = "dummy id";
	}
	public Student(String name){ //local variable
		this.name = name;
		System.out.println("1 param constructor");
	}
	public Student(String name, String id){
		this.name = name;
		this.id = id;
		System.out.println("2 param constructor");
		
	}
	public Student(String name, String id, float cgpa){
		this.name = name; //this keyword refers to the object it self
		this.id = id;
		this.cgpa = cgpa;
		System.out.println("3 param constructor");
		
	}
	
	void showInfo(){
		System.out.println("Name: " +name);
		System.out.println("Id: " +id);
		System.out.println("Cgpa: " +cgpa);
	}
	
}