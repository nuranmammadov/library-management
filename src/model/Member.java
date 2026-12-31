package model;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private final int id;
    private final String firstName;
    private final String lastName;
    private final String phoneNumber;
    private final List<Book> borrowedBooks =  new ArrayList<>();

    public Member(int id, String firstName, String lastName, String phoneNumber) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive integer: " + id);
        }

        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name must not be null or blank: " + firstName);
        }

        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name must not be null or blank: " + lastName);
        }

        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number must not be null or blank: " + phoneNumber);
        }

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    public void addBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book must not be null");
        }

        borrowedBooks.add(book);
    }

    public void removeBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book must not be null");
        }

        borrowedBooks.remove(book);
    }

    public boolean hasBook(int bookId) {

        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be a positive integer: " + bookId);
        }
        for (Book book : borrowedBooks) {
            if (book.getId() == bookId) {
                return true;
            }
        }
        return false;
    }

    public int getBorrowedCount() {
        return borrowedBooks.size();
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public List<Book> getBorrowedBooks() {
        return List.copyOf(borrowedBooks);
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", borrowedCounts=" + getBorrowedCount() +
                '}';
    }
}
