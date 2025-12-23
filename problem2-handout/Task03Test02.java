// Do not modify this file!

class Task03Test02 {
    public static void main(String[] args) {
        var canvas = Canvas.createInitialCanvas(7, 8, 'B');
        canvas[4][5] = 'R';
        canvas[3][3] = 'B';

        System.out.println("Initial canvas:");
        TestUtils.displayCanvas(canvas);

        var coordinates = new int[][] {{0,0}, {6,7}, {3,4}, {3,5}, {4,3}, {2,2}, {7,8}};
        var colors = new char[] {'.', 'R', 'B', 'R', 'B', 'R', 'B'};

        for (var i = 0; i < coordinates.length; i = i + 1) {
            var coord = coordinates[i];
            var r = coord[0];
            var c = coord[1];
            var color = colors[i];
            System.out.println("");
            System.out.println("Filling at (" + r + "," + c + ") "
                                + "with color '" + color + "'...");
            Canvas.fillHoriz(canvas, r, c, color);
            System.out.println("The canvas is now:");
            TestUtils.displayCanvas(canvas);
        }
    }
}
