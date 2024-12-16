package org.konstantinafonin.adventofcode.year2024.day6;

import common.Coordinate;
import common.Output;
import common.Resources;

public class First {

    private static final char GUARD = '^';
    private static final char WALL = '#';
    private static final char VISITED = 'X';

    private static final Coordinate VECTOR_NORTH = new Coordinate(-1, 0);
    private static final Coordinate VECTOR_EAST = new Coordinate(0, 1);
    private static final Coordinate VECTOR_SOUTH = new Coordinate(1, 0);
    private static final Coordinate VECTOR_WEST = new Coordinate(0, -1);

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day6/input_first.txt");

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
            matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = VISITED;
            nextCoordinate = guardCoordinate.add(Coordinate.VECTORS[currentVectorIndex]);

            if (!isInsideRoom(nextCoordinate, matrix)) {
                guardIsInTheRoom = false;
            } else if (isWall(nextCoordinate, matrix)) {
                currentVectorIndex = (currentVectorIndex + 1) % 4;
            } else {
                guardCoordinate = nextCoordinate;
            }

            System.out.println();
            Output.print(matrix);

        } while (guardIsInTheRoom);

        int result = 0;

        for (char[] chars : matrix) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (chars[x] == VISITED) {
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
}
