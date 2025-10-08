public class Account{
    private static int data=0;
    public Account(){
        System.out.println("Ac-D");
    }
    public Account(String name){
        System.out.println("Ac-P");
    }
    public static void setData(){
        data++;
    }
    public static int getData(){
        return data;
    }
    
}