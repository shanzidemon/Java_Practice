public class Student{
	private int id;
	private String name;
	private float cgpa;
	private String dept;
	private String address;
	
	public Student(){}
	public Student(int id, String name,String dept, float cgpa, String address){
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.cgpa = cgpa;
		this.address = address;
	}
	public Student(String id, String name,String dept, String cgpa, String address){
		this.id = Integer.parseInt(id);
		this.name = name;
		this.dept = dept;
		this.cgpa = Float.parseFloat(cgpa);
		this.address = address;
	}
	public Student(String stringData){ //"1,s1,cs,3.5,dhaka"
		String[] data = stringData.split(",");
		this.id = Integer.parseInt(data[0]);
		this.name = data[1];
		this.dept = data[2];
		this.cgpa = Float.parseFloat(data[3]);
		this.address = data[4];
		
	}
	public String toString(){
		String output = id+","+name+","+dept+","+cgpa+","+address+"\n";
		return output;
	}
	public String showInfoGUI(){
		String output = "Name: "+name +"\n"+
						"Id: "+id +"\n"+
						"Department: "+dept +"\n"+
						"Cgpa: "+cgpa +"\n"+
						"Address: "+address +"\n";
		return output;
	}
	public void showInfo(){
		
		System.out.println("Name: "+ name);
		System.out.println("Id: "+ id);
		System.out.println("Department: "+ dept);
		System.out.println("Cgpa: "+ cgpa);
		System.out.println("Address: "+ address);
	}



	
}