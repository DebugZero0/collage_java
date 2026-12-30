package IDP_school;
import java.util.ArrayList;
import java.util.List;

public class Register implements Aggregate{
	List<String> students=new ArrayList<>();
	
	public int getSize() {
		return students.size();
	}
	public List<String> StudentName(){
		return students;
	}
	public void addStudents(String name) {
		students.add(name);
	}
	
	@Override
	public Iterator createIterator() {
		return new StudentIterator(this); 
	}
}
