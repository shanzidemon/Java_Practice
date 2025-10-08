public class Managemet{
    public String name;
    public String id;
    public double cgpa;
    public Managemet(String name,String id){
        this.name=name;
        this.id=id;
    }
    public Managemet(String name,String id,double cgpa){
        this.name=name;
        this.id=id;
        this.cgpa=cgpa;
    }
    void display(){
        System.out.println{"name "+name+" id "+id}
    }
}