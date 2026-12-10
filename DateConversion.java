public class DateConversion {

	//Write a program to convert days into years and weeks.

	public static void main(String args[]){
	
	
	double days, years, weeks;
	days = 21;
	System.out.println("");
	System.out.println("Day: "+ days);
	
	years = days/365;
	System.out.println("Years = "+ years);
	
	weeks = days/7;	
	System.out.println("Weeks = "+ weeks);
	 
	}
}