package Iterative_DesignPattern;

public class Main {

	public static void main(String[] args) {
		Bookshelf b1=new Bookshelf();
		
		b1.addBook("Oops");
		b1.addBook("Os");
		b1.addBook("CD");
		
		
		// Creates an Iterator for the collection 
		Iterator itr=b1.createIterator();

		
		// Functions for iterator
		while(itr.hasNext()) {
			System.out.println(itr.getNext());
		}

	}

}
