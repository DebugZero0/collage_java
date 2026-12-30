package singleton;

public class Singleton {

	private static Singleton instance;
	
	private Singleton() {
		System.out.println("Object created");
	}

	public static Singleton getIns() {
		if (instance == null) {
			instance = new Singleton();
		}
		return instance;
	}

}
