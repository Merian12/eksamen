// Do not modify this file!

class TestUtils {
    public static void displayBooks(Book[] books) {
        System.out.println("List of books:");
        for (var b: books) {
            System.out.println(" - " + b.description());
        }
    }
}
