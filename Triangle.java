import java.util.Scanner;

public class Triangle {

	public static void main(String args[]){

	System.out.println();
	System.out.println("Finding third angle of triangle using two angles");
	
	int angleOne, angleTwo, angleThree;

	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter angle One: ");
	
	angleOne = sc.nextInt();

	System.out.println("Enter angle Two: ");
	
	angleTwo = sc.nextInt();
	
	angleThree = 180 - (angleOne + angleTwo);

	System.out.println("Third Angle will be: "+angleThree + " degree");
	}
}