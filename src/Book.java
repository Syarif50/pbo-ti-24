// Book.java
public class Book extends LibraryItem implements Borrowable {
    private String author;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    public void showInfo() {
        System.out.println("Buku: \"" + title + "\" (" + year + ") - Penulis: " + author +
                           " - Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    @Override
    public void borrow() {
        if (isBorrowed) {
            System.out.println("Buku \"" + title + "\" sedang tidak tersedia (sudah dipinjam).");
        } else {
            setBorrowed(true);
            System.out.println("Buku \"" + title + "\" berhasil dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (!isBorrowed) {
            System.out.println("Buku \"" + title + "\" tidak sedang dipinjam.");
        } else {
            setBorrowed(false);
            System.out.println("Buku \"" + title + "\" berhasil dikembalikan.");
        }
    }
}
