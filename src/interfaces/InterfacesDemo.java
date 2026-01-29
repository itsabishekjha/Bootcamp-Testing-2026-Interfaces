package interfaces;

interface FirstInterface {
	public void myMethod();
}
interface SecondInterface {
	public void myOtherMethod();
}

class Interfaces implements FirstInterface, SecondInterface {
	public void myMethod() {
		System.out.println("Enter Some Text..");
	}
	public void myOtherMethod() {
		System.out.println("Enter Some Other Text..");
	}
	
}
public class InterfacesDemo {
	public static void main(String[] args) {
		Interfaces myObj = new Interfaces();
		myObj.myMethod();
		myObj.myOtherMethod();
	}
}
