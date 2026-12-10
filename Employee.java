public class Employee {
	public static void main(String args[]){
	
	String name = "Sourabh";
	double salary,hra,da,incentive,pf,totalPay;

	salary = 30000;
	hra = 7.5;
	da = 10;
	incentive = 10.25;
	pf = 15;

	hra = hra*salary/100;
	da = da*salary/100;
	incentive = incentive*salary/100;
	pf = pf*salary/100;

	totalPay = salary+da+hra+incentive-pf;

	System.out.println("*************EMPLOYEE DETAILS****************");
	System.out.println("Employee Name:	"+name);
	System.out.println("Salary:	"+salary);
	System.out.println("HRA:	"+hra);
	System.out.println("DA:		"+da);
	System.out.println("Incentive	"+incentive);
	System.out.println("PF		"+pf);
	
	System.out.println("-------------------------------------");
		System.out.println("Total Pay		"+totalPay);

	}
}