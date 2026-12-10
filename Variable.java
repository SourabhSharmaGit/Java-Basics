/*	
Variable
	1. local variable ----> inside Method
	2. static/ class ----> inside the class and outside the Method, with static keyword
	3. non static / instance variable ----> inside the class and outside the Method

	note : 	1. static method ke andar non static variable nahi call hoga
		2. static variable is accessible in both static and non-static method
*/


public class Variable{

	int a = 10;       	//non static variable
	static int b = 20;	//static variable

	public static void main(String args[]){
	
	int c=30;		// local variable
	
	System.out.println("Local = "+ c);
	System.out.println("Static = "+ b);
      //System.out.println("non Static"+ a);

	// to access non static variable in static method using object creation of class
	
	Variable obj = new Variable();

	Variable oo = new Variable();

	System.out.println("non Static (obj): "+ obj.a);
	System.out.println("non Static (oo): "+ oo.a);	

	System.out.println("---------------------------");
	
	
	System.out.println("static - direct = "+ b);
	System.out.println("ststic - with class = "+ Variable.b);
	System.out.println("static - with obj = "+ obj.b);
	System.out.println("static - with obj = "+ oo.b);

	System.out.println("---------------------------");
	
	obj.a = 99999;
	oo.a = 11111;
	
	/*System.out.println("static - direct = "+ a);
	System.out.println("ststic - with class = "+ Variable.a);
	System.out.println("static - with obj = "+ obj.a);
	System.out.println("static - with obj = "+ oo.a);
*/

	System.out.println("---------------------------");
	
	obj.b = 99999;
	oo.b = 11111;
	
	System.out.println("static - direct = "+ b);
	System.out.println("ststic - with class = "+ Variable.b);
	System.out.println("static - with obj = "+ obj.b);
	System.out.println("static - with obj = "+ oo.b);


	

	
	
	
	}
}
