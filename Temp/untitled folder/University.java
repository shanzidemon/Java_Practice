public class University{
    public String universityName;
    public String universityAdress;
    private double budget;
    private String BOT;


public University(String universityName,String universityAdress,double budget,String BOT){
    this.universityName=universityName;
    this.universityAdress=universityAdress;
    this.budget=budget;
    this.BOT=BOT;
}
public void showinfo(){
    System.out.println("Name is "+universityName);
    System.out.println("Adress is "+universityAdress);
    System.out.println("Budger is "+budget);
    System.out.println("Board of Trustee is "+BOT);
}
}