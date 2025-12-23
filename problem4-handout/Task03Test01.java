// Do not modify this file!

class Task03Test01 {
    public static void main(String[] args) {
        var licenses = new String[][] {
            {"valid_username", "ValidPassword2", ""},
            {"valid_username", "ValidPassword2", null},
            {"valid_username", "ValidPassword2", "LK-04025890-70"},
            {"valid_username", "ValidPassword2", "LK-04225890-72"},
            {"valid_username", "ValidPassword2", "LK-04025890-070"},
            {"valid_username", "ValidPassword2", "LK-0402589-70"},
            {"valid_username", "ValidPassword2", "LK-040258900-70"},
            {"valid_username", "ValidPassword2", "LK-00020890-61"},
            {"valid_username", "ValidPassword2", "LK-04925899-88"},
            {"valid_username", "ValidPassword2", "LK-04925899-88-12"},
            {"valid_username", "ValidPassword2", "LK-94925899-97"},
            {"valid_username", "ValidPassword2", "LZ-94925899-97"},
            {"valid_username", "ValidPassword2", "LK-94965899-101"},
            {"valid_username", "ValidPassword2", "LK-94965899-0101"},
            {"valid_username", "ValidPassword2", "LK-94925899-097"},
            {"valid_username", "ValidPassword2", "LK-00020000-002"},
            {"valid_username", "ValidPassword2", "-"},
            {"valid_username", "ValidPassword2", "--"},
         };

        TestUtils.tryCreateLicense(licenses);
    }
}
