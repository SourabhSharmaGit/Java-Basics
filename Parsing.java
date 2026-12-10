public class Parsing{

	public static void main(String args[]){
	

	// Parsing refrence to primitive

	String sa = "12345";
	int ii = Integer.parseInt(sa);
	System.out.println(ii +10);

	String sf = "234.2345";
	float ff = Float.parseFloat(sf);
	System.out.println(ff);

	String x = "True";
	boolean bn = Boolean.parseBoolean(x);
	System.out.println(bn);


	// Parcing primitive to refrence
	int ji = 3456;
	String ss = String.valueOf(ji);
	System.out.println(ss + 10);
	}
}