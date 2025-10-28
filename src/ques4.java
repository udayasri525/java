
public class ques4 {
	public static int principal = 5000;
	static int rate = 5;
	static int time = 2;
	public static void calculateInterest()
	{
		double cal=(principal*rate*time)/100.0;
		System.out.println("interset=" + cal);
	}
	public static void main(String[] args) {
		
		calculateInterest();
	}

}
