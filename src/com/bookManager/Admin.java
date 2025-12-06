package com.bookManager;

import java.util.List;


public class Admin extends Credential {
	public static final String USER_NAME = "LocalAdmin";
	public static final String PASSWORD = "Admin@9090";

	private LibraryManagement library;

	public Admin(LibraryManagement library) {
		super();
		this.library = library;
	}
	
	public void addBook(Book book) {
		library.addBook(book);
	}
	public boolean removeBook(String title) {
		return library.removeBook(title);
	}
	
	public Book searchBookByTitle(String title) {
	   return library.searchBookByTitle(title);
	}
	public Book searchBookByISBN(String iSBN) {
		return library.searchBookByISBN(iSBN);
		
	}
	public List<Book> searchBookByAuthor(String author) {
		return library.searchBookByAuthor(author);
		
	}
	public List<Book> searchBookByGenre(String genre) {
        return library.searchBookByGenre(genre);	
	}
	public void displayBooks() {
		library.displayBooks();
	}

}
