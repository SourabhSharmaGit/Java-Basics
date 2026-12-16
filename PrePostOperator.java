public class PrePostOperator{
	
	public static void main(String args[]){
	
	int x = 10, a=12;
	++x;
	System.out.println(x);

	--x;
	System.out.println(x);

	x++;
	System.out.println(x);
	
	x--;
	System.out.println(x);

	a = a++ + a++ + a++ + a++ + a++ + a++;	
	System.out.println("Exercise 1: "+ a);

	a = 12;
	a=  a++ + a + ++a + a-- + a + --a + ++a + a + a++ - --a + a + a-- - a-- -a - --a;		
	System.out.println("Exercise 2: "+ a);

	}
}