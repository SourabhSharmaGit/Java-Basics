public class LogicalOpt{

	public static void main(String[] arg){
	
	int a = 123, b = 90, i = 0;
	
	System.out.print("a>b && b>70: ");
	System.out.println(a>b && b>70);

	System.out.print("a>b && b>100: ");
	System.out.println(a>b && b>100);

	System.out.print("a<b && b>70: ");
	System.out.println(a<b && b>70);

	System.out.print("a<b && b<50: ");
	System.out.println(a<b && b<50);

	System.out.print("!(a<b): ");
	System.out.println(!(a<b));
	
	System.out.println();
	
	System.out.print("(a>b) && (0 < i++): ");
	System.out.println((a>b) && (0 < i++));
	System.out.println("i = "+i);

	System.out.println();

	i = 0;
	System.out.print("(a>b) || (0 < i++): ");
	System.out.println((a>b) || (0 < i++));
	System.out.println("i = "+ i);

	System.out.println();
	
	System.out.print("(a<b) || (0 < i++): ");
	System.out.println((a<b) || (0 < i++));
	System.out.println("i = "+ i);
	}
}