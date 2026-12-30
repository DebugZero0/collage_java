package Inferance;

public interface Intro {
	
	static final String collage = "STCET";
	
	// only abstract methods are allowed
	public void greet();
	
	// Allowed From JAVA 8
	public static void announcement() {
		System.out.println("Admission complete");
	}
	public default void helper(String name) {
		System.out.println("Helper is called by "+name);
	}
}
