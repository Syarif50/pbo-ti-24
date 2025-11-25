// DigitalMedia.java
public class DigitalMedia extends LibraryItem implements Borrowable {
    private double fileSize; // in MB
    private String format;   // e.g., "PDF", "MP4"

    public DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: \"" + title + "\" (" + year + ") - Format: " + format +
                           " - Ukuran: " + fileSize + "MB - Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    @Override
    public void borrow() {
        if (isBorrowed) {
            System.out.println("Digital Media \"" + title + "\" sedang tidak tersedia (sudah dipinjam).");
        } else {
            setBorrowed(true);
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (!isBorrowed) {
            System.out.println("Digital Media \"" + title + "\" tidak sedang dipinjam.");
        } else {
            setBorrowed(false);
            System.out.println("Digital Media \"" + title + "\" berhasil dikembalikan.");
        }
    }
}
