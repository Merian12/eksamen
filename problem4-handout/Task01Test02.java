// Do not modify this file!

class Task01Test02 {
    public static void main(String[] args) {
        var usernames = new String[] {
            null,
            "",
            " ",
            "   ",
            "    ",
            " Hej ",
            "ABC123",
            "BoBjerg",
            "Bo Bjerg",
            "Bo Bjerg ",
            "user",
            "username",
            " username",
         };

        TestUtils.trySetUsername(usernames);
    }
}
