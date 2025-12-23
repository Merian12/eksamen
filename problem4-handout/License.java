class License {
    private String username;
    private String password;
    private String key;

    public License(String username, String password, String key) {
        this.username = username;
        this.password = password;
        this.key = key;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    // Is the given character a digit?
    private static boolean isDigit(char c) {
        if ((c >= '0') && (c <= '9')) {
            return true;
        } else {
            return false;
        }
    }
}
