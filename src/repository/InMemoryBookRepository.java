package repository;

import model.Book;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryBookRepository implements BookRepository {

    private final Map<Integer, Book> books = new LinkedHashMap<>();

    @Override
    public boolean add(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (books.containsKey(book.getId())) {
            return false;
        }

        books.put(book.getId(), book);
        return true;
    }

    @Override
    public Book findById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Book ID must be greater than 0");
        }

        return books.get(id);
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    @Override
    public void deleteById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Book ID must be greater than 0");
        }

        books.remove(id);
    }
}
