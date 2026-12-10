public class Converter{
	public static void main(String args[]){
	
	double celsius,fahrenheit,cm,meter,km,feet,inches;

	System.out.println();
	System.out.println("**************C to F******************");
	
	
	celsius = 24;
	fahrenheit = (celsius * 1.8)+32;
	
	
	System.out.println("Fahrenheit : "+fahrenheit);
	
	

	System.out.println();
	System.out.println("**************F to C******************");
	
		
	celsius = (fahrenheit - 32)/1.8;
	
	System.out.println("Celsius : "+celsius);

	System.out.println();
	System.out.println("**************CM to Meter******************");
	
	cm = 12000;
	
	meter = cm/100;

	System.out.println("Meter : "+meter);	
	
	System.out.println();
	System.out.println("**************Meter to KM******************");

	km = meter/1000;
	
	System.out.println("KiloMeter : "+km);


	System.out.println();
	System.out.println("**************Feet to CM******************");

	feet = 20;
	cm = feet*30.48;
	
	System.out.println("Centimeter : "+cm);

	System.out.println();
	System.out.println("**************Centimeter to Inches******************");

	inches = cm/2.54;
	
	System.out.println("Inches : "+inches);




	}

}