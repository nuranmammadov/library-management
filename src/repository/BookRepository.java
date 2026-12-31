package repository;

import model.Book;

import java.util.List;

public interface BookRepository {

    boolean add(Book book);
    Book findById(int id);
    List<Book> findAll();
    void deleteById(int id);
}
