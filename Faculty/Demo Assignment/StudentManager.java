import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class StudentManager{
	String path;
	
	public StudentManager(){
		path = "./student.txt";
	}
	
	public void writeStudent(Student s){
		
		File file = new File(path);
		try{
			FileWriter writer = new FileWriter(file,true);
			writer.write(s.toString());
			writer.flush();
			writer.close();
		}catch(Exception ex){
			
		}
	}
	public Student[] getAllStudents(){
		File file = new File(path);
		int count=0;
		try{
			Scanner sc = new Scanner(file);
			while(sc.hasNextLine()){
				sc.nextLine();
				count++;
			}
			
		}catch(Exception ex){}
		Student[] students = new Student[count];
		try{
			Scanner sc = new Scanner(file);
			for(int i=0;i<count;i++){
				String line = sc.nextLine(); // "1,s1,cs,3.45,Dhaka"
				Student s = new Student(line);
				students[i] = s;
			}
		}catch(Exception ex){
			
		}
		return students;
		
		
	}
}