// Do not modify this file!

class Task03Test01 {
    public static void main(String[] args) {
        var canvas = Canvas.createInitialCanvas(5, 6, '.');
        canvas[1][1] = canvas[2][0] = canvas[2][2] = canvas[2][3] = 'R';
        canvas[1][0] = canvas[2][1] = canvas[2][4] = canvas[3][2] = 'B';

        System.out.println("Initial canvas:");
        TestUtils.displayCanvas(canvas);

        var coordinates = new int[][] {{2,2}, {1,3}, {5,0}};
        var colors = new char[] {'B', 'R', 'R'};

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
