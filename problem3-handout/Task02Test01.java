// Do not modify this file!

class Task02Test01 {
    public static void main(String[] args) {
        var books = new Book[] {
            new EBook("The Stars My Destination", "Sidgwick & Jackson", 1956, 2.5),
            new PrintedBook("The Lord of the Rings", "Allen & Unwin", 1955, 1077),
            new PrintedBook("Stories of Your Life and Others", "Tor Books", 2002, 333),
            new EBook("The King of Elfland's Daughter", "G. P. Putnam's Sons", 1924, 1.6)
        };

        TestUtils.displayBooks(books);
    }

}
