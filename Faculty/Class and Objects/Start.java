public class Start{
	public static void main(String[] args){
		Student s0 = new Student();
		s0.name="Tanvir";
		Student s1 = new Student();// object creation
		Student s2 = new Student();
		Student s3 = new Student();
		s1.cgpa = (float)3.45; // 3.45f
		s1.id = "343455";
		s0.showInfo();
		s1.showInfo();
		
		Student s4 = new Student("Rahim");
		s4.showInfo();
		Student s5 = new Student("Karim","123");
		
		Student s6 = new Student("Abdul","124",3.45f);
		s6.showInfo();
	}
}