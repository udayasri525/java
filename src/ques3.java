
public class ques3 {
	public static int sub1 = 85; 
	static int sub2 = 90; 
	static int sub3 = 80;
	 public static void totalMarks()
	 {
		 System.out.println("total marks=" + (sub1+sub2+sub3));
	 }
	 public static void averageMarks()
	 {
		 double av=(sub1+sub2+sub3)/3.0;
		 System.out.println("averagemarks=" + av);
	 }
	public static void main(String [] args)
	{
		totalMarks();
		 averageMarks();
	}

}
