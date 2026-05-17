package LibraryManagementSystem.Model;

import java.io.Serializable;

public class Book implements Serializable {
    private int bookId;
    private String bookISBN;
    private String bookName;
    private String authorName;
    private float costPrice;
    private float rentalPrice;
    private int totalCopies;
    private int availableCopies;

    public Book(String authorName,
                int totalCopies,
                int availableCopies,
                int bookId,
                String bookISBN,
                String bookName,
                float costPrice,
                float rentalPrice) {
        this.authorName = authorName;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.bookId = bookId;
        this.bookISBN = bookISBN;
        this.bookName = bookName;
        this.costPrice = costPrice;
        this.rentalPrice = rentalPrice;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public float getCostPrice() {
        return costPrice;
    }

    public float getRentalPrice() {
        return rentalPrice;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public String getBookISBN() {
        return this.bookISBN;
    }

    public void setBookISBN(String bookISBN) {
        this.bookISBN = bookISBN;
    }

    public void setAvailableCopies(int copies) {
        this.availableCopies = copies;
    }
}
