package org.konstantinafonin.adventofcode.year2024.day4;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.ArrayList;
import java.util.List;

public class First {
    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day4/input_first.txt");

        Output.print(matrix);

        int matrixWidth = matrix[0].length;
        int matrixHeight = matrix.length;

        int result = 0;

        for (int y = 0; y < matrixHeight; y++) {
            for (int x = 0; x < matrixWidth; x++) {
                result += findXmas(y, x, matrix, matrixWidth, matrixHeight);
            }
        }

        System.out.println(result);
    }

    private static int findXmas(int y, int x, char[][] matrix, int matrixWidth, int matrixHeight) {
        List<Coordinate> arrayList = new ArrayList<>();
        int result = 0;
        // check east
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y, x + 1));
        arrayList.add(new Coordinate(y, x + 2));
        arrayList.add(new Coordinate(y, x + 3));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check west
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y, x - 1));
        arrayList.add(new Coordinate(y, x - 2));
        arrayList.add(new Coordinate(y, x - 3));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check south
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y + 1, x));
        arrayList.add(new Coordinate(y + 2, x));
        arrayList.add(new Coordinate(y + 3, x));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check north
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y - 1, x));
        arrayList.add(new Coordinate(y - 2, x));
        arrayList.add(new Coordinate(y - 3, x));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check north-east
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y - 1, x + 1));
        arrayList.add(new Coordinate(y - 2, x + 2));
        arrayList.add(new Coordinate(y - 3, x + 3));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check north-west
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y - 1, x - 1));
        arrayList.add(new Coordinate(y - 2, x - 2));
        arrayList.add(new Coordinate(y - 3, x - 3));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check south-west
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y + 1, x - 1));
        arrayList.add(new Coordinate(y + 2, x - 2));
        arrayList.add(new Coordinate(y + 3, x - 3));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        // check south-east
        arrayList.clear();
        arrayList.add(new Coordinate(y, x));
        arrayList.add(new Coordinate(y + 1, x + 1));
        arrayList.add(new Coordinate(y + 2, x + 2));
        arrayList.add(new Coordinate(y + 3, x + 3));
        result += findXmas(arrayList, matrix, matrixWidth, matrixHeight);

        return result;
    }

    private static int findXmas(List<Coordinate> coordinates, char[][] matrix, int matrixWidth, int matrixHeight) {
        StringBuilder result = new StringBuilder();
        for (Coordinate coordinate : coordinates) {
            if (coordinate.y >= 0 && coordinate.y < matrixWidth && coordinate.x >= 0 && coordinate.x < matrixHeight) {
                result.append(matrix[coordinate.getYInt()][coordinate.getXInt()]);
            }
        }

        String string = result.toString();
        return string.equals("XMAS") ? 1 : 0;
    }
}
