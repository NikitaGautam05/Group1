package Week5;

public class Excp {

	public static void main(String[] args) {
		Chcek c=new Chcek();
		try {
			
		c.checKAge();
		}
		catch(AgeException e) {
			System.out.println(e);
		}
		catch(Exception e1) {}
	}

}
class AgeException extends Exception{
	public AgeException(String message) {
		super(message);
	}
	
}
class Chcek{
	int age=-2;
	void checKAge() throws AgeException{
		if (age<0) {
			throw new AgeException("age cant be -ve");
		}
	}
}
