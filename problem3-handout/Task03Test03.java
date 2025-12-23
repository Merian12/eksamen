// Do not modify this file!

class Task03Test03 {
    public static void main(String[] args) throws java.io.IOException {
        var filename = "books3.txt";

        System.out.println("Reading books from the file: " + filename + "...");
        var books = Book.loadBooks(filename);

        TestUtils.displayBooks(books);
    }
}
