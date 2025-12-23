// Do not modify this file!

class Task02Test02 {
    public static void main(String[] args) {
        var passwords = new String[] {
            "",
            "password",
            "Password",
            "verylongpassword123",
            "VeryLongPassword",
            "abcD123",
            "abcD1234",
            null,
            "      X    ",
            "123aBcd456",
            "123abcd456",
            "This is a secret!1",
            "...and this is a secret, too!",
         };

        TestUtils.trySetPassword(passwords);
    }
}
