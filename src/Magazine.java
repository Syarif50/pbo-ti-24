// Magazine.java
public class Magazine extends LibraryItem implements Borrowable {
    private String edition;

    public Magazine(String title, int year, String edition) {
        super(title, year);
        this.edition = edition;
    }

    @Override
    public void showInfo() {
        System.out.println("Majalah: \"" + title + "\" (" + year + ") - Edisi: " + edition +
                           " - Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    @Override
    public void borrow() {
        if (isBorrowed) {
            System.out.println("Majalah \"" + title + "\" sedang tidak tersedia (sudah dipinjam).");
        } else {
            setBorrowed(true);
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (!isBorrowed) {
            System.out.println("Majalah \"" + title + "\" tidak sedang dipinjam.");
        } else {
            setBorrowed(false);
            System.out.println("Majalah \"" + title + "\" berhasil dikembalikan.");
        }
    }
}
