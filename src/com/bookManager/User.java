package com.bookManager;

import java.util.List;

public class User extends Credential {
	public static final String USER_NAME = "LocalUser";
	public static final String PASSWORD = "User@9090";

	private LibraryManagement library;

	public User(LibraryManagement library) {
		super();
		this.library = library;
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
