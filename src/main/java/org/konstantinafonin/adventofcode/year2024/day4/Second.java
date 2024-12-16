package org.konstantinafonin.adventofcode.year2024.day4;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.ArrayList;
import java.util.List;

public class Second {
    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day4/input_second.txt");

        Output.print(matrix);

        int matrixWidth = matrix[0].length;
        int matrixHeight = matrix.length;

        int result = 0;

        for (int y = 0; y < matrixHeight; y++) {
            for (int x = 0; x < matrixWidth; x++) {
                if (matrix[y][x] == 'A') {
                    result += findXmas(y, x, matrix, matrixWidth, matrixHeight);
                }
            }
        }

        System.out.println(result);
    }

    private static int findXmas(int y, int x, char[][] matrix, int matrixWidth, int matrixHeight) {
        List<Coordinate> arrayList = new ArrayList<>();

        int result = 0;

        // check NW-SE diagonal
        arrayList.add(new Coordinate(y - 1, x - 1));
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y + 1, x + 1));
        result += findMas(arrayList, matrix, matrixWidth, matrixHeight);

        // check SW-NE
        arrayList.clear();
        arrayList.add(new Coordinate(y + 1, x - 1));
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y - 1, x + 1));
        result += findMas(arrayList, matrix, matrixWidth, matrixHeight);

        return result == 2 ? 1 : 0;
    }

    private static int findMas(List<Coordinate> coordinates, char[][] matrix, int matrixWidth, int matrixHeight) {
        StringBuilder result = new StringBuilder();
        for (Coordinate coordinate : coordinates) {
            if (coordinate.y >= 0 && coordinate.y < matrixWidth && coordinate.x >= 0 && coordinate.x < matrixHeight) {
                result.append(matrix[coordinate.getYInt()][coordinate.getXInt()]);
            }
        }

        String string = result.toString();
        return string.equals("MAS") || string.equals("SAM") ? 1 : 0;
    }
}
