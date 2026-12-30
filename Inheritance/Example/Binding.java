package Example;

public class Binding {

	public static void main(String[] args) {
		Animal a =new Dog();
		a.eat(); // Animal
		
		Vehical b=new Car();
		b.spec(); // car
	}

}
// Static Binding - Resolved at compile time based on the reference type (Animal)
class Animal{
	static void eat() {
		System.out.println("Animal");
	}
}
class Dog extends Animal{
	static void eat() {
		System.out.println("Dog");
	}
}

// Dynamic Binding - Resolved at run time based on the actual object
class Vehical{ 
	void spec() {
		System.out.println("vehical");
	}
} 
class Car extends Vehical{
	@Override
	void spec() {
		System.out.println("Car");
	}
}
