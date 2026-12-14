package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Comment {

    private int ID;                    // 0 betyder, at kommentaren ikke er gemt i databasen endnu
    private String text;
    private LocalDateTime createdAt;
    private User author;

    // Bruges, når brugeren skriver en ny kommentar (tidspunktet er nu)
    public Comment(int ID, String text, User author) {
        this.ID = ID;
        this.text = text;
        this.author = author;
        this.createdAt = LocalDateTime.now();
    }

    // Bruges, når en kommentar hentes fra databasen (tidspunktet er gemt i forvejen)
    public Comment(int ID, String text, User author, LocalDateTime createdAt) {
        this.ID = ID;
        this.text = text;
        this.author = author;
        this.createdAt = createdAt;
    }

    public int getID() {
        return ID;
    }

    public String getText() {
        return text;
    }

    public User getAuthor() {
        return author;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return author.getUsername() + ": " + text;
    }
}