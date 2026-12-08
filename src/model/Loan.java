package model;

import java.time.LocalDate;

public class Loan {
    private int id;
    private User user;
    private Book book;
    private LoanDetails details;

    public Loan(int id, User user, Book book) {
        this.id = id;
        this.user = user;
        this.book = book;
        this.details = new LoanDetails(LocalDate.now(), LocalDate.now().plusDays(14));
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public LoanDetails getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return "Выдача #" + id + ": «" + book.getTitle() + "»"
                + " | выдана: " + details.getIssueDate()
                + " | вернуть до: " + details.getDueDate()
                + " | подтвердил: " + details.getConfirmedBy()
                + " | статус: " + details.getStatus();
    }
}
