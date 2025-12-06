package com.bookManager;

import java.util.List;

public abstract class Credential {
	public void addBook(Book book) {
		throw new UnsupportedOperationException();
	}
	public boolean removeBook(String title) {
		throw new UnsupportedOperationException();
	}
	
	public Book searchBookByTitle(String title) {
		throw new UnsupportedOperationException();
	}
	public Book searchBookByISBN(String iSBN) {
		throw new UnsupportedOperationException();
		
	}
	public List<Book> searchBookByAuthor(String author) {
		throw new UnsupportedOperationException();
		
	}
	public List<Book> searchBookByGenre(String genre) {
		throw new UnsupportedOperationException();
	
	}
	
	public void displayBooks() {
		throw new UnsupportedOperationException();
		
	}
	
}
