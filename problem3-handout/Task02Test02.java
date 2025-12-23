// Do not modify this file!

class Task02Test02 {
    public static void main(String[] args) {
        ClassTestUtils.checkSuperclass(EBook.class, Book.class);
        ClassTestUtils.checkConstructorImplPublic(EBook.class, new Class[] {String.class, String.class, int.class, double.class});
        ClassTestUtils.checkMethodImplPublic(EBook.class, "description", new Class[] {});;
        ClassTestUtils.checkFieldsPrivate(EBook.class);

        System.out.println("");

        ClassTestUtils.checkSuperclass(PrintedBook.class, Book.class);
        ClassTestUtils.checkConstructorImplPublic(PrintedBook.class, new Class[] {String.class, String.class, int.class, int.class});
        ClassTestUtils.checkMethodImplPublic(PrintedBook.class, "description", new Class[] {});;
        ClassTestUtils.checkFieldsPrivate(PrintedBook.class);
    }
}
