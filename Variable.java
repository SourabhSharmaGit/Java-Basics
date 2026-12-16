/*	
Variable
	1. local variable ----> inside Method body, it can called directly in that method.
	2. non static / instance variable ----> inside the class but outside the Method, instance variale should be called by object of that class.
	3. static/ class ----> inside the class and outside the Method, with static keyword, static variable is called by class name and directly or with obj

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


	// to access instance variable in static method using object creation of class
	
	Variable obj = new Variable();

	Variable oo = new Variable();

	System.out.println("instance (obj): "+ obj.a);
	System.out.println("instance (oo): "+ oo.a);	

	System.out.println("---------------------------");
	
	
	System.out.println("static - direct = "+ b);
	System.out.println("ststic - with class = "+ Variable.b);
	System.out.println("static - with obj = "+ obj.b);
	System.out.println("static - with obj = "+ oo.b);

	System.out.println("---------------------------");
	
	obj.a = 99999;
	oo.a = 11111;
	
	
	System.out.println("instance - with obj = "+ obj.a);
	System.out.println("instance - with obj = "+ oo.a);


	System.out.println("---------------------------");
	
	obj.b = 99999;
	oo.b = 11111;
	
	System.out.println("static - direct = "+ b);
	System.out.println("ststic - with class = "+ Variable.b);
	System.out.println("static - with obj = "+ obj.b);
	System.out.println("static - with obj = "+ oo.b);


	

	
	
	
	}
}
