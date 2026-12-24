package workshop2;

public class Q12 {
	public static void main(String[]args) {
		C c = new C();
		c.show();
	}
}
interface A{
	default void show() {
		System.out.println("im interface A");
	}
}
interface B{
	default void show() {
		System.out.println("im interface B");
	}
}

class C implements A, B{
	@Override
	public void show() {
		B.super.show();
		A.super.show();
	}
}


