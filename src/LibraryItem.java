// LibraryItem.java
public abstract class LibraryItem {
    protected String title;
    protected int year;
    protected boolean isBorrowed;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    protected void setBorrowed(boolean borrowed) {
        this.isBorrowed = borrowed;
    }

    // abstract method
    public abstract void showInfo();
}
