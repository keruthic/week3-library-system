package library;

import java.time.LocalDate;

public class Book {
    private String isbn;
    private String title;
    private String author;
    private int year;
    private boolean available;
    private String borrowedBy;
    private LocalDate dueDate;

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public String getBorrowedBy() { return borrowedBy; }
    public LocalDate getDueDate() { return dueDate; }

    public void borrow(String memberId) {
        this.available = false;
        this.borrowedBy = memberId;
        this.dueDate = LocalDate.now().plusWeeks(2);
    }

    public double returnBook() {
        double fine = 0;
        if (dueDate != null && LocalDate.now().isAfter(dueDate)) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, LocalDate.now());
            fine = daysLate * 5; // ₹5 per day
        }
        this.available = true;
        this.borrowedBy = null;
        this.dueDate = null;
        return fine;
    }

    public boolean isOverdue() {
        return dueDate != null && LocalDate.now().isAfter(dueDate);
    }

    public String toFileString() {
        return isbn + "," + title + "," + author + "," + year + "," +
                available + "," +
                (borrowedBy == null ? "null" : borrowedBy) + "," +
                (dueDate == null ? "null" : dueDate);
    }

    @Override
    public String toString() {
        return String.format("ISBN: %s | Title: %s | Author: %s | Year: %d | %s",
                isbn, title, author, year,
                available ? "Available" : "Borrowed by: " + borrowedBy);
    }
}