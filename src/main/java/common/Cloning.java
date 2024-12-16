package common;

import java.util.ArrayList;
import java.util.List;

public class Cloning {

    public static <T> List<T> clone(List<T> source) {
        return new ArrayList<>(source);
    }

    public static char[][] deepClone(char[][] matrix) {
        char[][] result = new char[matrix.length][matrix[0].length];

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                result[y][x] = matrix[y][x];
            }
        }

        return result;
    }

}
