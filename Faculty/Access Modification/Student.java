public class Student{
	private String name;
	private String id;
	private float cgpa;
	
	Student(){
		
	}
	//setter method
	public void setName(String name){
		this.name = name;
	}
	public void setId(String id){
		this.id = id;
	}
	//getter method
	public String getName(){
		return this.name;
	}
	public float getCgpa(){
		return this.cgpa;
	}
	public String getId(){
		return this.id;
	}
	
	public void calculateCgpa(){ //kind of setter method for calculative variables
		//grades by semester
		//credit completed 
		//cgpa calculation
		//this.cgpa = calclualtedvalue;
		
	}
	
	void showInfo(){
		System.out.println("Name : "+name);
		System.out.println("Id : "+id);
		System.out.println("Cgpa : "+cgpa);
	}
}