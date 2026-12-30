package Static;

public class variable {
	
	static int count=0; // Class variable 
	String name; 		// Instance variable
	int current_count;
	
	variable(String name){
		this.name=name;
		this.current_count=++count;
	}
	void display() {
		System.out.println(this.name+"\t"+this.current_count);
	}
	
	public static void main(String[] args) {
		variable vr1=new variable("var1");
		variable vr2=new variable("var2");
		
		vr1.display();
		vr2.display();
		
	}
}
