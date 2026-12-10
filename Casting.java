public class Casting{
	
	public static void main(String args[]){
	
	short s = 122;
	int i = s;
	System.out.println(i);

	float f = 6576.765f;
	double d = f;
	System.out.println(d);

	char c = 'B';
	int ii = c;
	System.out.println(ii);

	int is = 5461;
	short si = (short) is;
	System.out.println(si);

	double di = 67576.3423;
	int id = (int) di;
	System.out.println(id);

	int ic = 415;
	char ci = (char) ic;
	System.out.println(ci);

	float fl = 87687.7657f;
	long l = (long) fl;
	System.out.println(l); 
	}
}