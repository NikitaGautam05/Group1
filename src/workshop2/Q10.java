package workshop2;

public class Q10 {
	/**
	 * 
	 * @param a
	 * @param b
	 * @return
	 */
	public int add(int a, int b) {
		return a+b;
	}
	public static void main(String[]args) {
		
		Duck d = new Duck();
		d.fly();
		d.swim();
	}
}
interface Swimable{
	void swim();
}
interface Flyable{
	void fly();
}
class Duck implements Swimable, Flyable{
	
	public void swim() {
		System.out.println("I can swim");
	}
	public void fly() {
		System.out.println("I can fly");
	}
}

