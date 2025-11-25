// Main.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<LibraryItem> items = new ArrayList<>();

    public static void main(String[] args) {
        seedData();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Sistem Perpustakaan ===");
            System.out.println("Daftar Item:");
            for (int i = 0; i < items.size(); i++) {
                System.out.print((i + 1) + ". ");
                items.get(i).showInfo();
            }
            System.out.println((items.size() + 1) + ". Keluar");

            System.out.print("\nPilih item (" + 1 + "/" + items.size() + " or " + (items.size()+1) + " untuk keluar): ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Coba lagi.");
                continue;
            }

            if (choice == items.size() + 1) {
                System.out.println("Terima kasih. Program selesai.");
                break;
            }

            if (choice < 1 || choice > items.size()) {
                System.out.println("Pilihan tidak valid. Coba lagi.");
                continue;
            }

            LibraryItem selected = items.get(choice - 1);

            System.out.println("\nAksi:\n1. Pinjam\n2. Kembalikan\n3. Kembali ke menu utama");
            System.out.print("Masukkan pilihan: ");
            int action;
            try {
                action = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Kembali ke menu.");
                continue;
            }

            if (!(selected instanceof Borrowable)) {
                System.out.println("Item ini tidak dapat dipinjam/dikembalikan.");
                continue;
            }

            Borrowable b = (Borrowable) selected;
            if (action == 1) {
                b.borrow();
            } else if (action == 2) {
                b.returnItem();
            } else {
                // go back to main menu
            }
        }

        sc.close();
    }

    private static void seedData() {
        items.add(new Book("Clean Code", 2008, "Robert C. Martin"));
        items.add(new Magazine("National Geographic", 2023, "Vol. 140"));
        items.add(new DigitalMedia("Data Science Series", 2021, 512.5, "PDF"));
    }
}
