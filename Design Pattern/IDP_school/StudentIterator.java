package IDP_school;

public class StudentIterator implements Iterator{
	
	private int index;
	private Register CA; 
	
	StudentIterator(Register ca ){
		this.CA=ca;
		this.index=0;
	}

	@Override
	public boolean hasNext() {
		return index < CA.getSize();
	}

	@Override
	public String getName() {
		return CA.StudentName().get(index++);
	}

}

// component remembers the current student position and moves to the next student
