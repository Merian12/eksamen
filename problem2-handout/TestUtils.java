// Do not modify this file!

class TestUtils {
    public static void displayCanvas(char[][] canvas) {
        for (var row: canvas) {
            for (var pixel: row) {
                System.out.print(pixel);
            }
            System.out.println(""); // Line separator
        }
    }
}
