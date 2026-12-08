package service;

import model.Book;
import model.Member;
import model.Searchable;
import model.Borrowable;

import java.util.Map;

public interface LibraryService extends Searchable, Borrowable {

    Map<String, Book> getBooks();

    void addBook(Book book);

    void displayCatalog();

    void displayAvailableBooks();

    void reserveBook(String isbn, Member member);

    Member getNextReservation(String isbn);

    void displayRecentlyReturnedBooks();
}