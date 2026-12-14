public class MyFirst
{
	static public void main(String args[])
	{
		
		System.out.println("This is My First class main method");
		hello();
		
		MyFirst obj = new MyFirst();
		obj.show();
	}

	static void hello()
	{
		System.out.println("I am Hello method");
	}

	static
	{
		System.out.println("static block - is here");
	}

	void show()
	{
		System.out.println("I am show method - non-static");
	}
}