package Week5;

public class Test {
	public static void main(String[] args) {
		Calculation c=new Calculation();
//		c.calc();
		System.out.println(c.div(8,0));
	}
}

class Calculation{

	int div(int a, int b)throws ArithmeticException{
		try {
			
			try {
				return   a/b;
			}
			
		
		catch(ArithmeticException e) {
			System.out.println("cant divide by 0"+e);
			
		}
			return  b/a;}
		catch(Exception e) {
			System.out.println("exception"+e);
		}
		return 1;
		}
}





