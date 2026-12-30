package Example;

public class Data {
	public int a=10; 	
	protected int b=20; 
	int c=30; 			
	private int d=40; 	
	
	int getD() { // Getter
		return this.d;
	}
	void setD(int d) { // setter
		this.d=d;
	}
	
	public static void main(String[] args) {
		
		Data data=new Data();
		System.out.println(data.d);
	}
}

// Private variable cannot be accessed from different class use getters and setters for it 