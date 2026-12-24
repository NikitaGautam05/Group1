package workshop2;

public class Q8 {
	public static void main(String[]args) {
		WashinMachine w = new WashinMachine();
		w.operate();
		w.turnOn();
	}
}
abstract class Appliance{
	abstract void operate();
	public void turnOn() {
		System.out.println("Turned on successfully");
	}
}
class WashinMachine extends Appliance{
	public void operate(){
		System.out.println("Operated from washingMachine");
	}
}