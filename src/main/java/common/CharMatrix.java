package common;

public class CharMatrix {
    public static Coordinate findSymbol(char[][] matrix, char symbol) {
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (matrix[y][x] == symbol) return new Coordinate(y, x);
            }
        }
        throw new RuntimeException("can't find " + symbol);
    }
}
