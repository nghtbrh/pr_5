package university.university;

public class Library {
    protected int totalBooks;

    public Library(int totalBooks) {
        this.totalBooks = totalBooks;
    }

    public static void libraryInfo() {
        System.out.println("Library.libraryInfo() - бібліотечний клас");
    }

    @Override
    public String toString() {
        return "Library{" + totalBooks + " книг}";
    }
}
