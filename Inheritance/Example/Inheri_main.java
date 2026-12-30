package Example;

// child class
public class Inheri_main extends calculation{
	
	// Invoke parent class's constructor in child
	Inheri_main(String name, int ID) {
		super(name, ID);
		
	}

	void mul(int a,int b) {
		System.out.println("Multiplication ="+ a*b);
	}
	
	void display() {
		System.out.println("I am in child class");
	}
	void display_parent() {
		super.display();
	}

	public static void main(String[] args) {
		Inheri_main val= new Inheri_main("Ankan",12);
		val.mul(3, 2);  
		val.add(10, 12);
		val.sub(12,10);
		System.out.println(val.name);
		
		val.display();
		val.display_parent();
	}

}
