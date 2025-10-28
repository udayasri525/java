
public class ques9 {
	public static double dollarRate = 84.5;
	public static double convertToINR(double num)
	{
		
		return dollarRate*num;
	}
	public static void main(String[] args) {
		 System.out.println("for one dollar=" + convertToINR(1));
		 System.out.println("for ten dollars=" + convertToINR(10));
		 System.out.println("for hundered dollars=" + convertToINR(100));

	}

}
