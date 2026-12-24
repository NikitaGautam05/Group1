package week1;
public class Main {
    public static void main(String[] args) {
//    	Animal a=new Animal();
    	Dog d= new Dog();
    	d.eats();
    	Husky h= new Husky()
    	
    }
}
interface Husky{
	final int age=4;
	
	
}
abstract class abc{
	int age=3;
	abc(){}
}
class Animal{
	int age=4;
	Animal(){
		System.out.println(" Animal Constructor");
	}
	
	void eats() {
		System.out.println(" Animal eats");
	}
	String type(String colour, String type) {
		return colour ;
	}
	
}
class Dog extends Animal{
	void eats() {
	}
	int type(int a, int b) {
		return a+b;
	}
	
}
class Puppy extends Animal implements Husky{
	
}
