package constructors;

public class Student {
	// Instance variable
	int roll;
	String name;
	String address;
	
	// concrete Method
	void print() {
		System.out.println("Name\tRoll\tAddress");
		System.out.println(name+"\t"+roll+"\t"+address+"\n");
	}
	// Multiple constructor - constructor overloading
	
	// constructor chaining - No parameter , No body
	Student(){ 
		this("unknown");
	}
	Student(String name, int roll){
		this.name=name;
		this.roll=roll;
	}
	// this keyword is not used as different names are given 
	Student(String location){
		address=location;
	}
	// Copy constructor
	Student(Student obj){
		System.out.println("Copy of a student:");
		this.name=obj.name;
		this.roll=69; // modify
	}
}
