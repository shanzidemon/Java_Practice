import java.util.Scanner;
public class Start{
    public static void main(String[] args){
        String s1 = new String("Hello Java");
        String s2 = new String("Hello World");
        String s3 = "Hello Java";
        String s4 = "Hello Java";
        System.out.println(s1.length());
        System.out.println(s2.length());
        System.out.println(s2.charAt(6));
        System.out.println(s1.toUpperCase());
        System.out.println(s1);
        System.out.println(s1.toLowerCase());
        System.out.println(s1);
        System.out.println(s1==s3);
        System.out.println(s4==s3);
        System.out.println(s1.equals(s3));
        System.out.println(s1.equals(s4));
        System.out.println(s4.equals(s3));
        System.out.println(s3.substring(2,7)); //from 2 index to 7-1 index
        System.out.println(s3.substring(2)); //from 2 index to last index
        System.out.println(s3.substring(4)); //from 4 index to last index

        System.out.print("This is a line");
        System.out.println("This is another line");
        System.out.print("This is other line");
        System.out.println("This is 4 line");

        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the value of a: ");
        // int a = sc.nextInt(); // cin >> a;
        // System.out.println("The value of a is"+ a);

        System.out.print("Enter your roll no: ");
        int roll = sc.nextInt();

        sc.nextLine();

        System.out.print("Please enter your name: ");
        String name = sc.nextLine();
       

        System.out.println("Name: " + name +", Roll: "+roll);

        

        
    }
}