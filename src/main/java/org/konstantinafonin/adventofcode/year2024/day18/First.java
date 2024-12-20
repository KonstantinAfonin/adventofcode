package org.konstantinafonin.adventofcode.year2024.day18;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.maze.MazeUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class First {

    public static final int COORDINATES_TO_CONSIDER = 1024;

    private static class Field {
        private static final int HEIGHT = 71;
        private static final int WIDTH = 71;

        private final char[][] matrix;

        private final Coordinate startCoordinate;
        private final Coordinate endCoordinate;

        private final Map<Coordinate, Long> shortestDistances;

        public Field() {
            matrix = new char[Field.HEIGHT][Field.WIDTH];;

            startCoordinate = new Coordinate(0, 0);
            endCoordinate = new Coordinate(HEIGHT - 1, WIDTH - 1);

            shortestDistances = new HashMap<>();
            shortestDistances.put(startCoordinate, 0L);
        }

        private void calculateShortestDistances() {
            calculateShortestDistancesAt(startCoordinate);
        }

        private void calculateShortestDistancesAt(Coordinate coordinate) {

            long currentDistance = shortestDistances.get(coordinate);

            for (Coordinate vector : Coordinate.VECTORS) {

                long distanceWithStep = currentDistance + 1;

                Coordinate withStep = coordinate.add(vector);

                boolean foundShorterDistance = !shortestDistances.containsKey(withStep) || shortestDistances.get(withStep) > distanceWithStep;

                if (isValidStep(withStep) && foundShorterDistance) {
                    shortestDistances.put(withStep, distanceWithStep);
                    if (!endCoordinate.equals(withStep)) {
                        calculateShortestDistancesAt(withStep);
                    }
                }
            }
        }

        private boolean isValidStep(Coordinate coordinate) {
            return coordinate.isWithinMatix(matrix) && Coordinate.get(matrix, coordinate) != MazeUtils.WALL;
        }
    }

    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day18/input_first.txt");
        List<Coordinate> coordinates = Arrays.stream(lines).map(line -> {
            String[] splitted = line.split(",");
            return new Coordinate(Long.parseLong(splitted[0]), Long.parseLong(splitted[1]));
        }).toList();

        List<Coordinate> bytesFallen = coordinates.subList(0, COORDINATES_TO_CONSIDER);

        Field field = new Field();

        for (int y = 0; y < field.matrix.length; y++) {
            for (int x = 0; x < field.matrix[0].length; x++) {
                Coordinate currentCoordinate = new Coordinate(y, x);
                char currentChar;
                if (bytesFallen.contains(currentCoordinate)) {
                    currentChar = MazeUtils.WALL;
                } else {
                    currentChar = MazeUtils.EMPTY;
                }
                Coordinate.set(field.matrix, currentCoordinate, currentChar);
            }
        }

        Output.print(field.matrix);

        field.calculateShortestDistances();

        System.out.println("shortest distance at end coordinate = " + field.shortestDistances.get(field.endCoordinate));
    }
}
