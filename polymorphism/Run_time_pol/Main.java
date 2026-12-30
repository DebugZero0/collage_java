package Run_time_pol;

public class Main {

	public static void main(String[] args) {
		parent x = new child();
		x.voice();
//		x.activity; 
		x.personality();
		
	}

}

// You can access the attributes and methods of parent class only
// Only the methods of child with the same method signature (method name + parameter types) will be overridden 