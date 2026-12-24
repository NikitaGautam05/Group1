package week1;

import java.util.Scanner;

public class Resources {

	public static void main(String[] args) {
		Calc c= new Calc();
		c.div();
		
	}
}
class Calc{
	int a=10;
	int b=0;
	void div () {
		try {
			int div=a/b;
	System.out.println(div);
		}
		catch (ArithmeticException e) {
	System.out.println("error");
	}
		finally {
			
		}
		
		
	}
	
	
	
}
interface Animals{
	void sound() ;
}
class Dogs implements Animals{
	
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
	
}












