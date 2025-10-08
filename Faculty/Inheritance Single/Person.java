public class Person{
    protected int id;
    protected String name;
    private String dob;
    private String bg;
    private String address;


    public Person(){} //default cons
    public Person(int id, String name, String dob, String bg, String address){
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.bg = bg;
        this.address = address;
    }
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        String chk = name.substring(0,4);
        if(chk.equals("Mr. ")){
            this.name = name;
        }
        else{
            this.name = "Mr. "+name;
        }
            
    }
    public String getName(){
        return name;
    }
    public void setBg(String bg){
        this.bg =bg;
    }
    public String getBg(){
        return bg;
    }
    public void setAddress(String address){
        this.address  = address;
    }
    public String getAddress(){
        return address;
    }
    public void setDob(String dob){
        this.dob = dob;
    }
    public String getDob(){
        return dob;
    }

    public void showInfo(){
        System.out.println("---------Calling from Person----------");
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("Dob: " + dob);
        System.out.println("Blood Grp: " + bg);
        System.out.println("Address: " + address);
    }

}