import java.util.Scanner;

public class FahrToCelsius{
	public static void main(String args[]){
	
	double celsius,fahrenheit;

	Scanner sc = new Scanner(System.in);

	System.out.println("Enter Fahrenheit value: ");
	fahrenheit = sc.nextInt();	

		

	System.out.println();
	System.out.println("**************F to C******************");
	
		
	celsius = (fahrenheit - 32)/1.8;
	
	System.out.println("Celsius : "+celsius);
	}
}