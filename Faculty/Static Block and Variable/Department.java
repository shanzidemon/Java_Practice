public class Department{
	private int id;
	private String name;
	
	static int count;
	static {
		count = 10;
	}

	public Department(int id, String name){
		this.id = id;
		this.name = name;
		count++;
		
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
		System.out.println("Name: " + name);
		System.out.println("Id: " + id);
	}
}