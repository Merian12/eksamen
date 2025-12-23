// Do not modify this file!

class Task02Test01 {
    public static void main(String[] args) {
        var canvas = Canvas.createInitialCanvas(5, 6, '.');
        canvas[1][1] = canvas[2][2] = canvas[2][3] = 'R';
        canvas[1][2] = canvas[2][1] = canvas[2][4] = canvas[3][2] = 'B';

        System.out.println("Canvas:");
        TestUtils.displayCanvas(canvas);
        System.out.println("");

        var coordinates = new int[][] {{2,2}, {1,2}, {0,0}, {5,0}};

        for (var coord: coordinates) {
            var r = coord[0];
            var c = coord[1];
            System.out.print("Does the pixel at (" + r + "," + c + ") "
                                + "have a neighbor of the same color? ");
            if (Canvas.sameColorNeighbor(canvas, r, c)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}
