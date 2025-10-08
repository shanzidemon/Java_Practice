public class Start{
public static void main(String[]arg){
	byte b,c,d,e;
	byte a=(byte)Integer.parseInt("10");
	b=50;
	c=30;
	d=40;
	e=50;
	short sum=(short)(a+b+c+d+e);
	double avg=(double)sum/5;
		System.out.println("The Sum is :"+sum);
		System.out.println("The Averahe is :"+avg);
}
}