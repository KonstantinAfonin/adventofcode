package common;

public class Iterators {

    @FunctionalInterface
    public interface CellFunction {
        void execute(int y, int x, char[][] matrix);
    }

    public static void forEach(char[][] matrix, CellFunction function) {
        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                function.execute(y, x, matrix);
            }
        }
    }

//    for (int y = 0; y < matrix.length; y++) {
//        for (int x = 0; x < matrix[0].length; x++) {
//
//        }
//    }
}
