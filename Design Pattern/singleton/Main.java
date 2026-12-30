package singleton;

public class Main {

	public static void main(String[] args) {
		Singleton obj1 = Singleton.getIns(); // creates object and saves it
		Singleton obj2 = Singleton.getIns(); // returns the previous instance

		// ObjPool obj3=new ObjPool(); Not allowed as constructor is private
		
		System.out.println(obj1 == obj2);
	}

}
