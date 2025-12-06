package com.bookManager;

import java.util.ArrayList;
import java.util.List;

public class LibraryManagement {
	private List<Book> books;

	public LibraryManagement() {
		super();
		books = new ArrayList<Book>();
	}

	public void addBook(Book book) {
		books.add(book);
		System.out.println("Book Added Successfully......");
	}

	public Book searchBookByTitle(String title) {
		for (Book book : books) {
			if (book.getName().equals(title)) {
				return book;
			}
		}
		return null;
	}

	public Book searchBookByISBN(String iSBN) {
		for (Book book : books) {
			if (book.getISBN().equals(iSBN)) {
				return book;
			}
		}
		return null;
	}

	public List<Book> searchBookByAuthor(String author) {
		List<Book> authorList = new ArrayList<Book>();
		for (Book book : books) {
			if (book.getAuthor().equals(author)) {
				authorList.add(book);
			}
		}
		return authorList;
	}

	public List<Book> searchBookByGenre(String genre) {
		List<Book> genreList = new ArrayList<Book>();
		for (Book book : books) {
			if (book.getGenre().equals(genre)) {
				genreList.add(book);
			}
		}
		return genreList;
	}

	public boolean removeBook(String title) {
		return books.removeIf(b -> b.getName().equals(title));
	}

	public void displayBooks() {
		books.forEach(System.out::println);
	}

}
