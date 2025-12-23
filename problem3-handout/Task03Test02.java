// Do not modify this file!

class Task03Test02 {
    public static void main(String[] args) throws java.io.IOException {
        var filename = "books2.txt";

        System.out.println("Reading books from the file: " + filename + "...");
        var books = Book.loadBooks(filename);

        TestUtils.displayBooks(books);
    }
}
