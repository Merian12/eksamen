// Do not modify this file!

class TestUtils {
    public static void tryCreateLicense(String[][] licenseData) {
        for (var license: licenseData) {
            var username = license[0];
            var password = license[1];
            var key = license[2];

            System.out.println("Creating new License with:");
            System.out.println("         username '" + username + "'");
            System.out.println("         password '" + password + "'");
            System.out.println("         key '" + key + "'...");
            try {
                var lic = new License(username, password, key);
                System.out.println("    - OK: username = '" + lic.getUsername() + "'");
                System.out.println("          password '" + lic.getPassword() + "'");
                System.out.println("          key '" + lic.getKey() + "'");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("");
        }
    }

    public static void trySetUsername(String[] usernames) {
        var username = "valid_username";
        var password = "1ValidPassword";
        var key = "LK-10205099-68";
        System.out.println("Creating new License with:");
        System.out.println("         username '" + username + "'");
        System.out.println("         password '" + password + "'");
        System.out.println("         key '" + key + "'...");
        var lic = new License(username, password, key);
        for (var u: usernames) {
            System.out.println("");
            System.out.println("Setting the License username to '" + u + "'...");
            try {
                lic.setUsername(u);
                System.out.println("    - OK");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("    - The License object now has: ");
            System.out.println("          username '" + lic.getUsername() + "'");
            System.out.println("          password '" + lic.getPassword() + "'");
            System.out.println("          key '" + lic.getKey() + "'");
        }
    }

    public static void trySetPassword(String[] passwords) {
        var username = "user1234";
        var password = "ValidPassword12";
        var key = "LK-10205099-68";
        System.out.println("Creating new License with:");
        System.out.println("         username '" + username + "'");
        System.out.println("         password '" + password + "'");
        System.out.println("         key '" + key + "'...");
        var lic = new License(username, password, key);
        for (var p: passwords) {
            System.out.println("");
            System.out.println("Setting the License password to '" + p + "'...");
            try {
                lic.setPassword(p);
                System.out.println("    - OK");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("    - The License object now has: ");
            System.out.println("          username '" + lic.getUsername() + "'");
            System.out.println("          password '" + lic.getPassword() + "'");
            System.out.println("          key '" + lic.getKey() + "'");
        }
    }

    public static void trySetKey(String[] keys) {
        var username = "ScriptKiddie42";
        var password = "L3333333t!!";
        var key = "LK-10205099-68";
        System.out.println("Creating new License with:");
        System.out.println("         username '" + username + "'");
        System.out.println("         password '" + password + "'");
        System.out.println("         key '" + key + "'...");
        var lic = new License(username, password, key);
        for (var k: keys) {
            System.out.println("");
            System.out.println("Setting the License key to '" + k + "'...");
            try {
                lic.setKey(k);
                System.out.println("    - OK");
            } catch (IllegalArgumentException e) {
                System.out.println("    - Failed! " + e.getMessage());
            }
            System.out.println("    - The License object now has: ");
            System.out.println("          username '" + lic.getUsername() + "'");
            System.out.println("          password '" + lic.getPassword() + "'");
            System.out.println("          key '" + lic.getKey() + "'");
        }
    }
}
