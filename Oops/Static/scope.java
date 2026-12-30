package Static;

public class scope {
	static int a=10;
	int b=20;
	
	static void display() {
		System.err.println(a);
	}
	void print() {
		System.err.println(a);
		System.err.println(b);
	}
}

// static method only allows static variables
// Non ststic method can assess both static and non static variables
