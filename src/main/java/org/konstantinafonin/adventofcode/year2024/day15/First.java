package org.konstantinafonin.adventofcode.year2024.day15;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.Map;

public class First {

    private static class Field {

        private final char ROBOT = '@';
        private final char EMPTY = '.';
        private final char BOX = 'O';
        private final char WALL = '#';

        private final char[][] matrix;

        private Coordinate robotCoordinate;

        public Field(char[][] matrix) {
            this.matrix = matrix;

            for (int y = 0; y < matrix.length; y++) {
                for (int x = 0; x < matrix[0].length; x++) {
                    if (matrix[y][x] == ROBOT) {
                        robotCoordinate = new Coordinate(y, x);
                        Coordinate.set(matrix, robotCoordinate, EMPTY);
                    }
                }
            }
        }

        public void move(Coordinate vector) {
            Coordinate newCoordinate = robotCoordinate.add(vector);
            char coordinateContent = Coordinate.get(matrix, newCoordinate);

            if (newCoordinate.isWithinMatix(matrix) && coordinateContent != WALL) {

                if (coordinateContent == EMPTY) {
                    robotCoordinate = newCoordinate;
                } else if (coordinateContent == BOX) {
                    Coordinate afterBoxTrain = newCoordinate.add(vector);
                    while (afterBoxTrain.isWithinMatix(matrix) && Coordinate.get(matrix, afterBoxTrain) == BOX) {
                        afterBoxTrain = afterBoxTrain.add(vector);
                    }

                    if (afterBoxTrain.isWithinMatix(matrix) && Coordinate.get(matrix, afterBoxTrain) == EMPTY) {
                        Coordinate.set(matrix, newCoordinate, EMPTY);
                        Coordinate.set(matrix, afterBoxTrain, BOX);
                        robotCoordinate = newCoordinate;
                    }
                }

            }
        }

        public void output() {
            Coordinate.set(matrix, robotCoordinate, ROBOT);
            Output.print(matrix);
            Coordinate.set(matrix, robotCoordinate, EMPTY);
        }

        public long value() {
            long result = 0;

            for (int y = 0; y < matrix.length; y++) {
                for (int x = 0; x < matrix[0].length; x++) {
                    if (matrix[y][x] == BOX) {
                        result += (long) y * 100 + (long)x;
                    }
                }
            }

            return result;
        }
    }

    private static class Moves {
        private static final Map<Character, Coordinate> VECTORS = Map.of(
                '^', Coordinate.STEP_NORTH,
                'v', Coordinate.STEP_SOUTH,
                '<', Coordinate.STEP_WEST,
                '>', Coordinate.STEP_EAST
        );

        private final char[] moves;
        private int lastPosition;

        public Moves(char[] moves) {
            this.moves = moves;
            lastPosition = -1;
        }

        public Coordinate nextMove() {
            int nextPosition = ++lastPosition;
            if (nextPosition >= moves.length) return null;
            char move = moves[nextPosition];
            System.out.println("move = " + move);
            return VECTORS.get(move);
        }

    }

    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day15/input_first.txt"));
        String[] lineSplitted = line.split("\n\n");

        char[][] matrix = Resources.asCharMatrix(lineSplitted[0].split("\n"));

        char[] movesChars = lineSplitted[1].replace("\n", "").toCharArray();

        Field field = new Field(matrix);
        Moves moves = new Moves(movesChars);

        field.output();
        System.out.println();

        Coordinate nextMove;
        while ((nextMove = moves.nextMove()) != null) {
            field.move(nextMove);

            field.output();
            System.out.println();
        }

        System.out.println("field.value() = " + field.value());

    }
}
