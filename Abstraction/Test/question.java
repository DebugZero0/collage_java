package Test;

interface A{
	void print();
}
interface B extends A{
	void display();
}

public class question implements B{

	@Override
	public void print() {
		System.out.println("Hello");
		
	}
	
	@Override
	public void display() {
		System.out.println("World");
	}
//	public void main() {
//		print();
//		display();
//	}

	public static void main(String[] args) {
		question x =new question();
		x.display();
		x.print();
	}
}
// one interface extends another
