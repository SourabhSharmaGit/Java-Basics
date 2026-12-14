import java.util.Scanner;

public class Arithmetic{
	
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	double a,b,c;
	
	System.out.println("Enter First number: ");
	a = sc.nextDouble();	
	
	System.out.println("Enter Second number: ");
	b = sc.nextDouble();	
 
	System.out.println();	
	System.out.println("*******Addition*********");	
	
	

	c = a+b;
	System.out.println(a + " + " + b + " = " + c);

	System.out.println();	
	System.out.println("*******Substraction*********");	
	
	c = a-b;
	System.out.println(a + " - " + b + " = " + c);

	System.out.println();	
	System.out.println("*******Multiplication*********");	
	
	c = a*b;
	System.out.println(a + " x " + b + " = " + c);

	System.out.println();	
	System.out.println("*******Division*********");	
	
	c = a/b;
	System.out.println(a + " / " + b + " = " + c);
	}	
}