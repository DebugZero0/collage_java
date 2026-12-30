package Example;

// parent class
public class calculation {
	int z;
	String name;
	int ID;
	
	calculation(String name,int ID){
		this.ID=ID;
		this.name=name;
	}
	
	void add(int x,int y) {
		z=x+y;
		System.out.println("Addition= "+z);
	}
	
	void sub(int x,int y) {
		z=x-y;
		System.out.println("Substraction= "+z);
	}
	
	void display() {
		System.out.println("I am in parent class");
	}
}
