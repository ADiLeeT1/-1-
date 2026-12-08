package model;

public class Book {
    private int id;
    private String title;
    private Author author;
    private boolean available;

    public Book(int id, String title, Author author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "ID " + id + ": «" + title + "» — " + author.getName() + " (" + author.getCountry() + ")";
    }
}
