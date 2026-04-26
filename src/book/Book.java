package models;

import java.util.List;
import java.util.ArrayList;

public class Book {
    private int id;
    private String title;
    private String isbn;
    private int yearPublished;
    private int totalCopies;
    private int availableCopies;
    private String summary;
    private String language;
    private int pageCount;
    private List<Author> authors = new ArrayList<>();
    private List<Category> categories = new ArrayList<>();

    public Book(int id, String title, String isbn, int yearPublished, int totalCopies,
                int availableCopies, String summary, String language, int pageCount) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.yearPublished = yearPublished;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.summary = summary;
        this.language = language;
        this.pageCount = pageCount;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public int getAvailableCopies() { return availableCopies; }
    public List<Author> getAuthors() { return authors; }
    public List<Category> getCategories() { return categories; }

    // Metoder för att lägga till relationer (för M:M tabellerna)
    public void addAuthor(Author author) { this.authors.add(author); }
    public void addCategory(Category category) { this.categories.add(category); }
}