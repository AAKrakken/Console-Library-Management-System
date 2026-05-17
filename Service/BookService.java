package LibraryManagementSystem.Service;

import LibraryManagementSystem.Model.Book;

import java.util.*;

public class BookService {
    List<Book> booksList = new ArrayList<>();

    public void addBook(Book book) {
        booksList.addLast(book);
    }

    public void updateBook(Book book) {
        for(int i = 0; i < booksList.size(); i++) {
            Book updateBook = booksList.get(i);
            if(updateBook.getBookId() == book.getBookId()) {
                booksList.set(i, book);
            } else {
                booksList.add(book);
            }
        }
    }

    public void removeBook(Book book) {
        if(booksList.stream().anyMatch(b -> b.getBookId() == book.getBookId())) {
            booksList.remove(book);
        }
    }

    public Book searchBookByName(String bookName) {
        Optional<Book> searchBook = booksList.stream()
                .filter(b -> b.getBookName().equals(bookName))
                .findFirst();
        return searchBook.orElse(null);
    }

    public Book searchBookByISBN(String bookISBN) {
        Optional<Book> searchBook = booksList.stream()
                .filter(b -> b.getBookISBN().equals(bookISBN))
                .findFirst();
        return searchBook.orElse(null);
    }

    public boolean checkAvailability(Book book) {
        return book.getAvailableCopies() > 0;
    }

}
