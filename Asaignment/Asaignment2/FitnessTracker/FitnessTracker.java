public class FitnessTracker{
    private double weight;
    private int age;
    private char gender;
    private double height;


    public FitnessTracker(){

}
    public FitnessTracker(double weight,int age,char gender,double height){
    this.weight=weight;
    this.age=age;
    this.gender=gender;
    this.height=height;
}
public void setWeight(double weight){
    this.weight=weight;
}
public double getWeight(){
    return weight;
}


public void setAge(int age){
    this.age=age;
}
public int getAge(){
    return age;
}
public void setGender(char gender){
    this.gender=gender;
}
public char getGender(){
    return gender;
}
public void setHeight(double height){
    this.height=height;
}
public double getHeight(){
    return height;
}

    public double calculateBMI(){
    return weight/Math.pow((height*0.3048),2);
}
    public double calculateBMR(){
    if(gender=='m'){
        return 88.362+(13.397*weight)+(4.799*(height*0.3048))-(5.677*age);

    }
    else{
        return 447.593+(9.247*weight)+(3.098*(height*0.3048))-(4.330*age);
    }
}
    public double calculateDailyCaloriesIntake(double activityLevel){
    return calculateBMR()*activityLevel;
}
}
