package org.konstantinafonin.adventofcode.year2024.day12;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.ArrayList;
import java.util.List;

public class First {

    private static final char EMPTY_CELL = '.';

    private static long perimeter = 0;
    private static long square = 0;
    private static final List<Coordinate> visitedCoordinates = new ArrayList<>();
    private static final char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day12/input_first.txt");

    private static void addToValues(Coordinate coordinate) {
        square++;
        visitedCoordinates.add(coordinate);
        char currentCell = getCell(coordinate);

        for (Coordinate vector : Coordinate.VECTORS) {
            Coordinate stepAside = coordinate.add(vector);
            if (!stepAside.isWithinMatix(matrix) ||
                getCell(stepAside) == EMPTY_CELL && !visitedCoordinates.contains(stepAside) ||
                getCell(stepAside) != EMPTY_CELL && getCell(stepAside) != currentCell) {
                perimeter++;
            } else {
                if (!visitedCoordinates.contains(stepAside)) addToValues(stepAside);
            }
        }

        matrix[coordinate.getYInt()][coordinate.getXInt()] = EMPTY_CELL;
    }

    private static char getCell(Coordinate coordinate) {
        return matrix[coordinate.getYInt()][coordinate.getXInt()];
    }

    public static void main(String[] args) {


        long result = 0;

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (matrix[y][x] != EMPTY_CELL) {

                    Coordinate coordinate = new Coordinate(y, x);
                    char cellValue = getCell(coordinate);

                    addToValues(coordinate);

                    System.out.printf("perimeter %s and square %s for %s\n", perimeter, square, cellValue);

                    Output.print(matrix);

                    result += perimeter * square;

                    perimeter = 0;
                    square = 0;
                    visitedCoordinates.clear();
                }
            }
        }

        System.out.println(result);
    }
}
