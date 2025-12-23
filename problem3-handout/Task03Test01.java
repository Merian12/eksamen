// Do not modify this file!

class Task03Test01 {
    public static void main(String[] args) throws java.io.IOException {
        var filename = "books1.txt";

        System.out.println("Reading books from the file: " + filename + "...");
        var books = Book.loadBooks(filename);

        TestUtils.displayBooks(books);
    }
}
