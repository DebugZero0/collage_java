package Example;

class parent{
	String color="white";
	
	void age() {
		System.out.println("Age of parent");
	}
	parent(){
		System.out.println("parent called by super constructor");
	}
}
class child extends parent{
	String color="black";
	
	void age() {
		System.out.println("Age of child");
	}
	
	void display() {
		System.out.println(color);
		System.out.println(super.color);
		
		age();
		super.age();
	}
	child(){
		super();
	}
}

public class super_use{
	public static void main(String[] args) {
		child c=new child();
		c.display();
	}
}
