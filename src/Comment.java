import java.time.LocalDateTime;

public class Comment {

    private int ID;
    private String text;
    private LocalDateTime createdAt;
    private User author;

    public Comment(int ID, String text, User author) {
        this.ID = ID;
        this.text = text;
        this.createdAt = createdAt;
        this.author = author;
    }

    @Override
    public String toString() {
        return author.getUsername() + "(" + createdAt + "): " + text;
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
}
