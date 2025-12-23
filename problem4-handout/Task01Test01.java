// Do not modify this file!

class Task01Test01 {
    public static void main(String[] args) {
        var licenses = new String[][] {
            {null, "Password123", "LK-10205099-68"},
            {"", "Password123", "LK-10205099-68"},
            {" ", "Password123", "LK-10205099-68"},
            {"   ", "Password123", "LK-10205099-68"},
            {"    ", "Password123", "LK-10205099-68"},
            {" Hej ", "Password123", "LK-10205099-68"},
            {"ABC123", "Password123", "LK-10205099-68"},
            {"BoBjerg", "Password123", "LK-10205099-68"},
            {"Bo Bjerg", "Password123", "LK-10205099-68"},
            {"Bo Bjerg ", "Password123", "LK-10205099-68"},
            {"user", "Password123", "LK-10205099-68"},
            {"username", "Password123", "LK-10205099-68"},
            {" username", "Password123", "LK-10205099-68"},
         };

        TestUtils.tryCreateLicense(licenses);
    }
}
