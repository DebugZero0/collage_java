package Iterative_DesignPattern;

import java.util.*;

public class Bookshelf implements Collection {

	private List<String> Books = new ArrayList<>();

	public void addBook(String Book) {
		Books.add(Book);
	}

	public List<String> getBooks() {
		return Books;
	}

	@Override
	public Iterator createIterator() {

		return new Bookshelf_Iterator(this);
	}

}
