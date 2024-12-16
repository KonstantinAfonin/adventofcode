package org.konstantinafonin.adventofcode.year2024.day15;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Second {

    private static class Field {

        private final char ROBOT = '@';
        private final char EMPTY = '.';
        private final char BOX_LEFT = '[';
        private final char BOX_RIGHT = ']';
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
            // TODO -- implement

            Coordinate newCoordinate = robotCoordinate.add(vector);
            char coordinateContent = Coordinate.get(matrix, newCoordinate);

            if (newCoordinate.isWithinMatix(matrix) && coordinateContent != WALL) {

                if (coordinateContent == EMPTY) {
                    robotCoordinate = newCoordinate;
                } else if (isBox(coordinateContent)) {

                    // horizontal move
                    if (vector.equals(Coordinate.STEP_EAST) || vector.equals(Coordinate.STEP_WEST)) {

                        Coordinate afterBoxTrain = newCoordinate.add(vector);

                        while (afterBoxTrain.isWithinMatix(matrix) && isBox(Coordinate.get(matrix, afterBoxTrain))) {
                            afterBoxTrain = afterBoxTrain.add(vector);
                        }

                        if (afterBoxTrain.isWithinMatix(matrix) && Coordinate.get(matrix, afterBoxTrain) == EMPTY) {

                            Coordinate negatedVector = vector.negate();

                            Coordinate to = afterBoxTrain;
                            Coordinate from = afterBoxTrain.add(negatedVector);

                            while (!to.equals(newCoordinate)) {
                                Coordinate.set(matrix, to, Coordinate.get(matrix, from));
                                to = from;
                                from = from.add(negatedVector);
                            }

                            Coordinate.set(matrix, newCoordinate, EMPTY);
                            robotCoordinate = newCoordinate;
                        }
                    } else {

                        Map<Coordinate, Character> cellsToMove = new HashMap<>();

                        Set<Coordinate> surface = new HashSet<>();

                        // initial surface: the box
                        surface.add(newCoordinate);
                        surface.add(getSecondBoxCoordinate(newCoordinate));

                        // calculating new surface:
                        // if current surface touches stones -- go away
                        // if current surface touches boxes -- add the whole box to the new surface
                        // if there's no new boxes on the surface -- can start moving

                        do {

                            Set<Coordinate> newSurface = new HashSet<>();

                            for (Coordinate surfaceCoordinate : surface) {
                                cellsToMove.put(surfaceCoordinate, Coordinate.get(matrix, surfaceCoordinate));

                                Coordinate targetCoordinate = surfaceCoordinate.add(vector);
                                char targetCoordinateContent = Coordinate.get(matrix, targetCoordinate);
                                if (targetCoordinateContent == WALL) {
                                    return;
                                } else if (isBox(targetCoordinateContent)) {
                                    newSurface.add(targetCoordinate);
                                    newSurface.add(getSecondBoxCoordinate(targetCoordinate));
                                }
                            }

                            surface = newSurface;

                        } while (!surface.isEmpty());

                        // movement:

                        for (Coordinate coordinateToMove : cellsToMove.keySet()) {
                            Coordinate.set(matrix, coordinateToMove, EMPTY);
                        }

                        // TODO -- update all the coordinates

                        for (Map.Entry<Coordinate, Character> entry : cellsToMove.entrySet()) {
                            Coordinate.set(matrix, entry.getKey().add(vector), entry.getValue());
                        }

                        robotCoordinate = newCoordinate;
                    }
                }
            }
        }

        private Coordinate getSecondBoxCoordinate(Coordinate boxCoordinate) {
            if (Coordinate.get(matrix, boxCoordinate) == BOX_LEFT) {
                return boxCoordinate.add(Coordinate.STEP_EAST);
            } else {
                return boxCoordinate.add(Coordinate.STEP_WEST);
            }
        }

        private boolean isBox(char cellContent) {
            return BOX_LEFT == cellContent || BOX_RIGHT == cellContent;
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
                    if (matrix[y][x] == BOX_LEFT) {
                        result += (long) y * 100 + (long) x;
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
        String line = new String(Resources.readBytes("adventofcode/year2024/day15/input_second.txt"));
        String[] lineSplitted = line.split("\n\n");

        String[] fieldLines = lineSplitted[0].split("\n");

        for (int i = 0; i < fieldLines.length; i++) {
            String fieldLine = fieldLines[i];
            fieldLine = fieldLine.replaceAll("#", "##");
            fieldLine = fieldLine.replaceAll("\\.", "..");
            fieldLine = fieldLine.replaceAll("@", "@.");
            fieldLine = fieldLine.replaceAll("O", "[]");
            fieldLines[i] = fieldLine;
        }

        char[] movesChars = lineSplitted[1].replace("\n", "").toCharArray();

        char[][] matrix = Resources.asCharMatrix(fieldLines);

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
