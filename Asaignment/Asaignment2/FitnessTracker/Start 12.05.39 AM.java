public class Start{
    public static void main(String[]args){
        FitnessTracker p1=new FitnessTracker(60,20,'m',6);
        System.out.println("BMI is "+p1.calculateBMI());
        System.out.println("BMR is "+p1.calculateBMR());
        System.out.println("Daily calorie Intake "+p1.calculateDailyCaloriesIntake(1.5));
    }
}