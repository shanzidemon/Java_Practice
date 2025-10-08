import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class StudentManager{
	String filePath;
	
	public StudentManager(){
		filePath = "./data.txt";
	}
	public void writeStudent(Student s){
		//writing a student in file
		File file = new File(filePath);
		
		try{
			FileWriter writer = new FileWriter(file,true);
			writer.write(s.toString());
			writer.flush();
			writer.close();
		}catch(Exception ex){
			System.out.println("Exception");
		}
	}
	public Student[] getAllStudents(){
		//reading students from file
		File file = new File(filePath);
		int count=0;
		try{
			Scanner sc = new Scanner(file);
			while(sc.hasNextLine()){
				sc.nextLine();
				count++;
			}
		}catch(Exception ex){
			
		}
		Student[] students = new Student[count];
		try{
			Scanner sc =new Scanner(file);
			for(int i=0;i<count;i++){
				String line = sc.nextLine();
				Student s = new Student(line);
				students[i] = s;
			}
		}catch(Exception ex){
			
		}
		return students;
		
	}
}