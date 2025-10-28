
public class module {
	public static int Add(int num1,int num2){
		return num1+num2;
	}
	public static int sub(int num1,int num2){
		return num1-num2;
	}
	public static int mul(int num1,int num2){
		return num1*num2;
	}
	public static double div(double num1,double num2){
		return num1/num2;
	}

	public static void main(String [] args) {
		int result1=Add(2,3);
		 System.out.println( result1);
		int result2=sub(2,3);
		 System.out.println( result2);
		int result3=mul(2,3);
		 System.out.println( result3);
		double result4=div(2.0,3.0);
		 System.out.println( result4);
	}

}

