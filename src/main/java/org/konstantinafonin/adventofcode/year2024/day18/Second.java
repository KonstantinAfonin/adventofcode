package org.konstantinafonin.adventofcode.year2024.day18;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.maze.Maze;
import common.maze.MazeUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Second {

    public static final int COORDINATES_TO_CONSIDER_INITIALLY = 1024;

    private static class Field {
        private static final int HEIGHT = 71;
        private static final int WIDTH = 71;

        private final char[][] matrix;

        private final Coordinate startCoordinate;
        private final Coordinate endCoordinate;

        private final Map<Coordinate, Long> shortestDistances;

        private boolean canReachEnd;

        public Field() {
            matrix = new char[Field.HEIGHT][Field.WIDTH];;

            startCoordinate = new Coordinate(0, 0);
            endCoordinate = new Coordinate(HEIGHT - 1, WIDTH - 1);

            shortestDistances = new HashMap<>();
        }

        private void calculateShortestDistances() {
            shortestDistances.clear();
            shortestDistances.put(startCoordinate, 0L);
            canReachEnd = false;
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
                    } else {
                        canReachEnd = true;
                    }
                }
            }
        }

//        public boolean canTravelBackToStart() {
//            return canTravelBackFrom(endCoordinate);
//        }
//
//        public boolean canTravelBackFrom(Coordinate coordinate) {
//
//            for (Coordinate vector : Coordinate.VECTORS) {
//                Coordinate withStep = coordinate.add(vector);
//
//                if (withStep.equals(startCoordinate)) {
//                    return true;
//                }
//
//                if (isValidStep(withStep) && shortestDistances.get(withStep) < shortestDistances.get(coordinate)) {
//                    boolean canTravelBack = canTravelBackFrom(withStep);
//                    if (canTravelBack) {
//                        return true;
//                    }
//                }
//            }
//
//            return false;
//        }

        private boolean isValidStep(Coordinate coordinate) {
            return coordinate.isWithinMatix(matrix) && Coordinate.get(matrix, coordinate) != MazeUtils.WALL;
        }
    }

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();

        String[] lines = Resources.readLines("adventofcode/year2024/day18/input_second.txt");
        List<Coordinate> fallenBytesCoordinates = Arrays.stream(lines).map(line -> {
            String[] splitted = line.split(",");
            return new Coordinate(Long.parseLong(splitted[0]), Long.parseLong(splitted[1]));
        }).toList();

        List<Coordinate> initialFallenBytes = fallenBytesCoordinates.subList(0, COORDINATES_TO_CONSIDER_INITIALLY);

        Field field = new Field();

        for (int y = 0; y < field.matrix.length; y++) {
            for (int x = 0; x < field.matrix[0].length; x++) {
                Coordinate currentCoordinate = new Coordinate(y, x);
                char currentChar;
                if (initialFallenBytes.contains(currentCoordinate)) {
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

        List<Coordinate> subsequentFallenBytes = fallenBytesCoordinates.subList(COORDINATES_TO_CONSIDER_INITIALLY, fallenBytesCoordinates.size());

        Iterator<Coordinate> iterator = subsequentFallenBytes.iterator();

        Coordinate nextFallenCoordinate;

        do {
            nextFallenCoordinate = iterator.next();
            System.out.println("looking at " + nextFallenCoordinate);
            Coordinate.set(field.matrix, nextFallenCoordinate, MazeUtils.WALL);
            field.calculateShortestDistances();
        } while (field.canReachEnd);

        System.out.println("nextFallenCoordinate = " + nextFallenCoordinate);

        long endTime = System.currentTimeMillis();

        System.out.println(endTime - startTime);
    }
}
