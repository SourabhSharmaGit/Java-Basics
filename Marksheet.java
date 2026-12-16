import java.util.Scanner;

public class Marksheet{

	public static void main(String[] args){
	
	int eng, hindi, maths, chem, phy, total;
	double average, percentage;

	Scanner sc = new Scanner(System.in);
	
	System.out.println();
	System.out.println("Marks should be out of 100 for each subject");
	System.out.println();			
	
	System.out.println("Enter English Marks: ");
	eng = sc.nextInt();

	System.out.println("Enter Hindi Marks: ");
	hindi = sc.nextInt();

	System.out.println("Enter Maths Marks: ");
	maths = sc.nextInt();

	System.out.println("Enter Chemistry Marks: ");
	chem = sc.nextInt();

	System.out.println("Enter Physics Marks: ");
	phy = sc.nextInt();
	
	total = eng + hindi + maths + chem + phy;
	System.out.println("Total Marks: "+ total);

	average = total/5;
	System.out.println("Average Marks: "+ average);

	percentage = total*100/500;
	System.out.println("Percentage: "+ percentage + "%");				 
	}
}