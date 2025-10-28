
public class ques6 {
	public static int marks1 = 78;
	static int marks2 = 85;
	static int marks3 = 90;
	 public static int total()
	 {
		 int sum=marks1+marks2+marks3;
		 return sum;
	 }
	 public static double percentage()
	 {
		 double per=(total()/300.0)*100;
		 System.out.println("total sum=" + total());
		System.out.println("percentage=" + per);
		return per;
	 }
	public static void main(String[] args) {
		
		percentage();
	}

}
