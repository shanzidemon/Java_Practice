import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Start{
	public static void main(String[] args){
		//File Reading
		File file = new File("./data.txt");
		Student students[] = new Student[3];
		try{
			Scanner sc = new Scanner(file);
			
			
			//System.out.println(line);
			/*Student s1 = new Student(line);
			students[0] = s1;
			line = sc.nextLine();
			Student s2 = new Student(line);
			students[1] = s2;
			line = sc.nextLine();
			Student s3 = new Student(line);
			students[2] = s3;*/
			//s1.showInfo();
			int count=0;
			while(sc.hasNextLine()){
				String line = sc.nextLine();
				Student s = new Student(line);
				students[count] = s;
				count++;
				
			}
			
		}catch(Exception ex){
			
		}
		
		for(int i=0;i<students.length;i++){
			students[i].showInfo();
		}
		
		
		
		
		//File Writing
		/*Student s1= new Student("3,S1,EEE,3.47,Dhaka");
		Student s2 = new Student(1,"S2","CS",3.45f,"Dhaka");
		Student s3 = new Student("1,S3,CS,3.45,Dhaka");
		Student[] students = new Student[3];
		students[0] = s1;
		students[1] = s2;
		students[2] = s3;
		
		File file = new File("./data.txt");
		try{
			FileWriter writer = new FileWriter(file,true);
			for(int i=0;i<students.length;i++){
				writer.write(students[i].toString());
			}
			
			writer.flush();
			writer.close();
		}catch(Exception ex){
			System.out.println("Exception");
		}*/
		
		//Exception Demo
		/*int a =10;
		int b = 4;
		System.out.println(a/b);
		int[] arr = new int[3] ;
		try{
			System.out.println(arr[4]);
		}catch(Exception ex){
			System.out.println("Exception Occured");
		}
		
		
		System.out.println("After Exception");*/
	}
}