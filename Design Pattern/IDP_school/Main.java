package IDP_school;

public class Main {

	public static void main(String[] args) {
		Register x=new Register();
		
		Iterator itr=x.createIterator();
		
		x.addStudents("Ankan");
		x.addStudents("Raju");
		x.addStudents("Vikash");
		
		while(itr.hasNext()) {
			System.out.println(itr.getName()); 
		}
	}

}
