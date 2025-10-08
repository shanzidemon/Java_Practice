public class Student{
	private String id;
	private String name;
	static int demo;
	
	static{
		System.out.println("Static 1 from Student");
	}
	
	public Student(){}
	public Student(String id, String name){
		this.id = id;
		this.name = name;
	}
	public void setId(String id){
		this.id = id;
	}
	static{
		System.out.println("Static 2 from Student");
	}
	public String getId(){
		return id;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return name;
	}
	public void showInfo(){
		System.out.println("Name: " + name);
		System.out.println("Id: " + id);
	}
	static{
		System.out.println("Static 3 from Student");
	}
}