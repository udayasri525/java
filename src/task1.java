public class task1{
	public static int a=20;
	static int b=30;
	public static void sum()
	{
		int s=a+b;
		System.out.println("sum=" + s);
	}
	public static void average() {
		sum();
		int av=(a+b)/2;
		System.out.println("average=" + av);
	}
	public static void main(String [] args)
	{
		average();
	}
}
