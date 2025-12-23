// Do not modify this file!

class Task01Test01 {
    public static void main(String[] args) {
        ClassTestUtils.checkClassAbstract(Book.class);
        ClassTestUtils.checkConstructorImplPublic(Book.class, new Class[] {String.class, String.class, int.class});
        ClassTestUtils.checkMethodImplPublic(Book.class, "description", new Class[] {});
        ClassTestUtils.checkFieldsPrivate(Book.class);
    }
}
