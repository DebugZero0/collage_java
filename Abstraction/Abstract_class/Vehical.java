package Abstract_class;

public abstract class Vehical {
	
	//Instance Variable
	String name;
	int ID;
	
	// Abstract method => NO implementation is given
	abstract void greet();
	
	// concrete method
	void class1() {
		System.out.println("From vehical class");
	}
}

// If an abstract method is present then its class have to be abstract 