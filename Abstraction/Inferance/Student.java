package Inferance;

public class Student implements Intro , Intro2{
	
	String name;
	
	Student(String name){
		this.name=name;
	}
	@Override
	public void greet() { 
		System.out.println("My name is :"+this.name);
	}
	@Override
	public void intro() {
		System.out.println("Im thinking");
	}
	public void display() {
		System.out.println("My name is: "+this.name+"\tDept: "+Intro2.field+"\tCollage: "+Intro.collage);
	}
	
	public static void main(String[] args) {
		Student st1=new Student("Aakash");
		Student st2=new Student("Binod");
		
		
		st1.display();
		st2.display();
		
		Intro.announcement();
		st1.helper(st1.name);
	}

}

// Multiple interfaces are inherited