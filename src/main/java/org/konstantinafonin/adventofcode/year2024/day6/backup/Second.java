package org.konstantinafonin.adventofcode.year2024.day6.backup;

import common.Coordinate;
import common.Output;
import common.Resources;

public class Second {

    private static final char GUARD = '^';
    private static final char WALL = '#';
    private static final char EMPTY = '.';

    private static final char VISITED_VERTICAL = '|';
    private static final char VISITED_HORIZONTAL = '-';
    private static final char VISITED_MIXED = '+';


    private static final Coordinate VECTOR_NORTH = new Coordinate(-1, 0);
    private static final Coordinate VECTOR_EAST = new Coordinate(0, 1);
    private static final Coordinate VECTOR_SOUTH = new Coordinate(1, 0);
    private static final Coordinate VECTOR_WEST = new Coordinate(0, -1);

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day6/input_second.txt");

        boolean guardIsInTheRoom = true;

        Coordinate guardCoordinate = null;

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (matrix[y][x] == GUARD) {
                    guardCoordinate = new Coordinate(y, x);
                }
            }
        }

        assert guardCoordinate != null;

        Output.print(matrix);

        System.out.println(guardCoordinate);

        int currentVectorIndex = 0;

        Coordinate nextCoordinate;

        do {
            visit(guardCoordinate, currentVectorIndex, matrix);
            nextCoordinate = guardCoordinate.add(Coordinate.VECTORS[currentVectorIndex]);

            if (!isInsideRoom(nextCoordinate, matrix)) {
                guardIsInTheRoom = false;
            } else if (isWall(nextCoordinate, matrix)) {
                currentVectorIndex = (currentVectorIndex + 1) % 4;
                visit(guardCoordinate, currentVectorIndex, matrix);
            } else {
                guardCoordinate = nextCoordinate;
            }

            System.out.println();
            Output.print(matrix);

        } while (guardIsInTheRoom);

        int result = 0;

        for (char[] chars : matrix) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (chars[x] == VISITED_MIXED || chars[x] == VISITED_HORIZONTAL || chars[x] == VISITED_VERTICAL) {
                    result++;
                }
            }
        }

        System.out.println(result);
    }

    private static boolean isWall(Coordinate coordinate, char[][] matrix) {
        return matrix[coordinate.getYInt()][coordinate.getXInt()] == WALL;
    }

    private static boolean isInsideRoom(Coordinate coordinate, char[][] matrix) {
        return coordinate.y >= 0 && coordinate.y < matrix.length && coordinate.x >= 0 && coordinate.x < matrix[0].length;
    }

    private static void visit(Coordinate guardCoordinate, int currentVectorIndex, char[][] matrix) {

        char currentState = matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()];

        if (currentVectorIndex == 0 || currentVectorIndex == 2) {
            if (currentState != '.' && currentState != VISITED_VERTICAL) {
                matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = VISITED_MIXED;
            } else {
                matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = VISITED_VERTICAL;
            }
        } else {
            if (currentState != '.' && currentState != VISITED_HORIZONTAL) {
                matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = VISITED_MIXED;
            } else {
                matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = VISITED_HORIZONTAL;
            }

        }
    }
}
