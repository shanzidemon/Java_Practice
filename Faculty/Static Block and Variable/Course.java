public class Course{
	private int id;
	private String name;
	
	static{
		System.out.println("Static 1 from Course");
	}
	
	public Course(){
		System.out.println("Course Default Constructor");
	}
	public Course(int id, String name){
		this.id = id;
		this.name = name;
	}
	public void setId(int id){
		this.id = id;
	}
	public void setName(String name){
		this.name = name;
	}
	public int getId(){
		return id;
	}
	public String getName(){
		return name;
	}
	public void showInfo(){
		System.out.println("Name: "+ name);
		System.out.println("Id: "+ id);
	}
	static{
		System.out.println("Static 4 from Course");
	}
}
