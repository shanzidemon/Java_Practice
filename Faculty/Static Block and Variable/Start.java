public class Start{
	public static void main(String[] args){
		System.out.println(Student.demo);
		Student s1 = new Student();
		Student s2 = new Student("1234", "S2");
		//Department d1 = new Department(); //not allowed
		Department d2 = new Department(2,"CS");
		System.out.println("Department Count: " + d2.count);
		for(int i=1;i<=10;i++){
			new Department(i+2,"D"+i);
		}
		System.out.println("Department Count: " + d2.count);
		Department d3 = new Department(3,"EEE");
		System.out.println("Department Count: " + d2.count);
		System.out.println("Department Count: " + d3.count);
		System.out.println("Department Count: " + Department.count);
		
		Course c1 = new Course();
		Course c2 = new Course();
		
		
		
	}
}