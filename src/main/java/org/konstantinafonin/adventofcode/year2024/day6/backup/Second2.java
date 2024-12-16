package org.konstantinafonin.adventofcode.year2024.day6.backup;

import common.Coordinate;
import common.Output;
import common.Resources;

public class Second2 {

    private static final char GUARD = '^';
    private static final char WALL = '#';
    private static final char EXTRA_WALL = 'O';

    private static final Coordinate VECTOR_NORTH = new Coordinate(-1, 0);
    private static final Coordinate VECTOR_EAST = new Coordinate(0, 1);
    private static final Coordinate VECTOR_SOUTH = new Coordinate(1, 0);
    private static final Coordinate VECTOR_WEST = new Coordinate(0, -1);

    private static final char[] OUTGOING_DIRECTION = {'N', 'E', 'S', 'W'};

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day6/input_second.txt");

        Coordinate guardCoordinate = null;

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (matrix[y][x] == GUARD) {
                    guardCoordinate = new Coordinate(y, x);
                }
            }
        }

        assert guardCoordinate != null;

        int currentVectorIndex = 0;

        Coordinate nextCoordinate;

        boolean guardIsInTheRoom = true;

        int result = 0;

        do {
            nextCoordinate = guardCoordinate.add(Coordinate.VECTORS[currentVectorIndex]);

            if (!isInsideRoom(nextCoordinate, matrix)) {
                guardIsInTheRoom = false;
            } else if (isWall(nextCoordinate, matrix)) {
                currentVectorIndex = (currentVectorIndex + 1) % 4;
            } else {
                char outgoingDirection = OUTGOING_DIRECTION[currentVectorIndex];

                matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = outgoingDirection;

                char[][] matrixClone = deepClone(matrix);
                matrixClone[nextCoordinate.getYInt()][nextCoordinate.getXInt()] = EXTRA_WALL;
                if (hasCycle(matrixClone, guardCoordinate)) {
                    result++;
                    System.out.println("has cycle at " + nextCoordinate);
                    Output.print(matrixClone);
                }

                guardCoordinate = nextCoordinate;
            }

        } while (guardIsInTheRoom);

        System.out.println(result);
    }

    private static boolean hasCycle(char[][] matrix, Coordinate guardCoordinate) {

        boolean guardIsInTheRoom = true;

        assert guardCoordinate != null;

        int currentVectorIndex = 0;

        Coordinate nextCoordinate;

        do {
            nextCoordinate = guardCoordinate.add(Coordinate.VECTORS[currentVectorIndex]);
            System.out.println("next coordinate is " + nextCoordinate);

            if (!isInsideRoom(nextCoordinate, matrix)) {
                System.out.println("guard is outside of the room");
                guardIsInTheRoom = false;
            } else if (isWall(nextCoordinate, matrix)) {
                currentVectorIndex = (currentVectorIndex + 1) % 4;
            } else {
                char outgoingDirection = OUTGOING_DIRECTION[currentVectorIndex];

                if (matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] == outgoingDirection) {
                    System.out.println("matrix at " + guardCoordinate + " already has " + outgoingDirection + " and current vector is " + Coordinate.VECTORS[currentVectorIndex]);
                    return true;
                }

                matrix[guardCoordinate.getYInt()][guardCoordinate.getXInt()] = outgoingDirection;
                System.out.println("going towards " + outgoingDirection + " to " + nextCoordinate);
                guardCoordinate = nextCoordinate;
            }

        } while (guardIsInTheRoom);
        System.out.println("finished");

        return false;
    }

    private static boolean isWall(Coordinate coordinate, char[][] matrix) {
        return matrix[coordinate.getYInt()][coordinate.getXInt()] == WALL || matrix[coordinate.getYInt()][coordinate.getXInt()] == EXTRA_WALL;
    }

    private static boolean isInsideRoom(Coordinate coordinate, char[][] matrix) {
        return coordinate.y >= 0 && coordinate.y < matrix.length && coordinate.x >= 0 && coordinate.x < matrix[0].length;
    }

    private static char[][] deepClone(char[][] matrix) {
        char[][] result = new char[matrix.length][matrix[0].length];

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                result[y][x] = matrix[y][x];
            }
        }

        return result;
    }
}
