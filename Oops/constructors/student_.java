package constructors;

public class student_ {

	void main(String[] args) {
		Student s1=new Student(); // Default constructor
		Student s2=new Student("Ankan",12);
		Student s3=new Student("Howrah");
		s1.print();
		s2.print();
		s3.print();
		
		Student s4=new Student(s2); // s2 student is passed
		s4.print(); 
	}

}
