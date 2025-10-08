public class Main{
	public static void main(String[] args){
		StudentManager sm = new StudentManager();
		Student[] students = sm.getAllStudents();
		for(int i=0;i<students.length;i++){
			students[i].showInfo();
		}
		System.out.println(students.length);
	}
}