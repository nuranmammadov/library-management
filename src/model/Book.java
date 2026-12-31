package model;

import java.time.LocalDate;

public class Book {

    private final int id;
    private final String title;
    private final String author;
    private final String genre;
    private final int publicationYear;
    private boolean available;

    private Book(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.author = builder.author;
        this.genre = builder.genre;
        this.publicationYear = builder.publicationYear;
        this.available = true;
    }

    public static Builder builder() {
        return new Builder();
    }


    public static class Builder {
        private int id;
        private String title;
        private String author;
        private String genre;
        private int publicationYear;

        public Builder setId(int id) {
            this.id = id;
            return this;
        }

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setAuthor(String author) {
            this.author = author;
            return this;
        }

        public Builder setGenre(String genre) {
            this.genre = genre;
            return this;
        }

        public Builder setPublicationYear(int publicationYear) {
            this.publicationYear = publicationYear;
            return this;
        }

        public Book build() {

            if (id <= 0) {
                throw new IllegalArgumentException("Book id must be greater than 0: " + id);
            }

            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Title cannot be null or empty: " + title);
            }

            if (author == null || author.isBlank()) {
                throw new IllegalArgumentException("Author cannot be null or empty: " + author);
            }

            if (genre == null || genre.isBlank()) {
                throw new IllegalArgumentException("Genre cannot be null or empty: " + genre);
            }

            int year = LocalDate.now().getYear();

            if (publicationYear < 0 || publicationYear > year) {
                throw new IllegalArgumentException("Publication year must be between 0 and " + year + ": " + publicationYear);
            }

            return new Book(this);
        }


    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", publicationYear=" + publicationYear +
                ", available=" + available +
                '}';
    }
}
