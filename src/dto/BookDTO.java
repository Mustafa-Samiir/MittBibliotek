package dto;

public class BookDTO {
    private int id;
    private String title;
    private String isbn;
    private int availableCopies;

    // Uppdaterad konstruktor som nu tar emot ID som första parameter
    public BookDTO(int id, String title, String isbn, int availableCopies) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.availableCopies = availableCopies;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public int getAvailableCopies() { return availableCopies; }

    @Override
    public String toString() {
        // Formaterar utskriften så att ID syns tydligt först
        // %-3d betyder att ID tar upp 3 tecken, %-30s betyder att titeln tar upp 30 tecken
        return String.format("ID: %-3d | Titel: %-30s | ISBN: %-15s | Tillgängliga: %d",
                id, title, isbn, availableCopies);
    }
}