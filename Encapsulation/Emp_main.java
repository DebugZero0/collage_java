
public class Emp_main {

	void main(String[] args) {
		Employee emp=new Employee("ANkan","male",20000);
		System.out.println("Getting pvt data :"+emp.getBalance());
		emp.setBalance(9000);
		System.out.println("Modify pvt data :"+emp.getBalance());
		
	}

}
