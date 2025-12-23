// Do not modify this file!

class Task02Test01 {
    public static void main(String[] args) {
        var licenses = new String[][] {
            {"valid_username", "", "LK-04025890-70"},
            {"valid_username", "password", "LK-04025890-70"},
            {"valid_username", "Password", "LK-04025890-70"},
            {"valid_username", "verylongpassword123", "LK-04025890-70"},
            {"valid_username", "VeryLongPassword", "LK-04025890-70"},
            {"valid_username", "abcD123", "LK-04025890-70"},
            {"valid_username", "abcD1234", "LK-04025890-70"},
            {"valid_username", null, "LK-04025890-70"},
            {"valid_username", "      X    ", "LK-04025890-70"},
            {"valid_username", "123aBcd456", "LK-04025890-70"},
            {"valid_username", "123abcd456", "LK-04025890-70"},
            {"valid_username", "This is a secret!1", "LK-04025890-70"},
            {"valid_username", "...and this is a secret, too!", "LK-04025890-70"},
         };

        TestUtils.tryCreateLicense(licenses);
    }
}
