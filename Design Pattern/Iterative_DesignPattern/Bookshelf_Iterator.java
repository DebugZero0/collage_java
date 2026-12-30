package Iterative_DesignPattern;

public class Bookshelf_Iterator implements Iterator {

	Bookshelf bookshelf;
	int index;

	Bookshelf_Iterator(Bookshelf bookshelf) {
		this.bookshelf = bookshelf;
		this.index = 0;
	}

	@Override
	public boolean hasNext() {

		return index < bookshelf.getBooks().size();
	}

	@Override
	public String getNext() {
		if(hasNext()) {
			return bookshelf.getBooks().get(index++);
		} 
		return null;
	}

}
