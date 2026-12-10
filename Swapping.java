public class Swapping{
	public static void main(String args[]){
	
	
	int a,b,temp;
	a=22;
	b=11;
	
	
	temp = a;
	a=b;
	b=temp;

	//System.out.println("A = "+a);

	//System.out.println("B = "+b);


	System.out.println("---------------before swaping-----------");
	a=10;
	b=20;
	System.out.println("A = "+a);

	System.out.println("B = "+b);

	
	a = a+b;
	b= a-b;
	a= a-b;
	System.out.println("---------------after swaping-----------");
	
	System.out.println("A = "+a);

	System.out.println("B = "+b);

		}
}

