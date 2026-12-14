import java.util.Scanner;

public class CelsiusToFahr{
	public static void main(String args[]){
	
	double celsius,fahrenheit;

	Scanner sc = new Scanner(System.in);

	System.out.println("Enter Celsius value: ");
	celsius = sc.nextInt();	

	System.out.println();
	System.out.println("**************C to F******************");
	
	
	
	fahrenheit = (celsius * 1.8)+32;
	
	
	System.out.println("Fahrenheit : "+fahrenheit);
	
	

	System.out.println();
	System.out.println("**************F to C******************");
	
		
	celsius = (fahrenheit - 32)/1.8;
	
	System.out.println("Celsius : "+celsius);
	}
}