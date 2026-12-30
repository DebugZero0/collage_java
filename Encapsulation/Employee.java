
public class Employee {
	String name;
	String gender;
	private int balance;
	
	// Default constructor...
	Employee(){
		
	}
	Employee(String name,String gender,int balance){
		this.name=name;
		this.gender=gender;
		this.balance=balance;
	}
	// Getter method
	public int getBalance() {
		return this.balance;
	}
	// Setter method
	public void setBalance(int balance) {
		this.balance=balance;
	}
}
