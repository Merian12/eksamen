// Do not modify this file!

class Task02Test02 {
    public static void main(String[] args) {
        var canvas = Canvas.createInitialCanvas(7, 9, 'R');
        canvas[1][1] = canvas[2][4] = canvas[2][5] = canvas[2][6] = canvas[4][5] = canvas[3][3] = 'R';
        canvas[1][2] = canvas[3][2] = canvas[4][2] = canvas[4][6] = canvas[4][7] = 'B';
        canvas[4][8] = '.';

        System.out.println("Canvas:");
        TestUtils.displayCanvas(canvas);
        System.out.println("");

        var coordinates = new int[][] {{1,1}, {1,2}, {3,2}, {4,2}, {4,5}, {4,6}, {4,7},
                                       {4,8}, {2,4}, {2,5}, {3,3}};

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
