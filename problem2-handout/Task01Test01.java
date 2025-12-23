// Do not modify this file!

class Task01Test01 {
    public static void main(String[] args) {
        var sizes = new int[][] {{5,6}, {3,12}, {4,5}, {1,1}};
        var borderColors = new char[] {'.', 'B', 'R'};

        for (var size: sizes) {
            var rows = size[0];
            var cols = size[1];
            var borderColor = borderColors[rows % 3]; // Pick border color
            System.out.println("Canvas of size " + rows + "x" + cols +
                                " with border color '" + borderColor + "':");
            var canvas = Canvas.createInitialCanvas(rows, cols, borderColor);
            TestUtils.displayCanvas(canvas);
            System.out.println("");
        }
    }
}
