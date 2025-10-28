
public class ques7 {
	public static int x = 10; 
	static int y = 20;
	public static void swap() 
	{
		
		 x=x+y;
       y=x-y;
       x=x-y;
       System.out.println("after swapping:" + x + "," + y );
		
	}
	public static void main(String[] args) {
		System.out.println("before swapping:" + x + "," + y );
		swap();

	}

}
