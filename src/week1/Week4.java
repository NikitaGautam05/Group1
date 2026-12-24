package week1;

public class Week4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int age=12;
	try {
		if(age<18) {
			throw new AgeException();
		}
	}catch(AgeException e) {
		e.printStackTrace();
	}
		System.out.println("Checking Age");
	}

}
class AgeException extends RuntimeException{
	public AgeException() {
		super("Age cannot be less tha 18");
	}
}
