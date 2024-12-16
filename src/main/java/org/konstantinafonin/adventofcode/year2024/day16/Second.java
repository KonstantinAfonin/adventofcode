package org.konstantinafonin.adventofcode.year2024.day16;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Second {

    private static class DirectedValues {
        private final Map<Coordinate, Long> values;
        public DirectedValues() {
            values = new HashMap<>();
        }

        public Long getValue(Coordinate vector) {
            return values.get(vector);
        }

        public void setValue(Coordinate vector, Long value) {
            values.put(vector, value);
        }
    }

    private static class Maze {
        private static final char START = 'S';
        private static final char END = 'E';
        private static final char WALL = '#';
        private static final char EMPTY = '.';
        private static final char STEP = '@';

        private final char[][] matrix;
        private final DirectedValues[][] leastKnownValues;
        private final Coordinate startCoordinate;
        private final Coordinate endCoordinate;

        public Maze(char[][] matrix) {
            this.matrix = matrix;

            startCoordinate = findSymbol(START);
            endCoordinate = findSymbol(END);

            leastKnownValues = new DirectedValues[matrix.length][matrix[0].length];

            for (int y = 0; y < leastKnownValues.length; y++) {
                for (int x = 0; x < leastKnownValues[0].length; x++) {
                    leastKnownValues[y][x] = new DirectedValues();
                }
            }
        }

        private Coordinate findSymbol(char symbol) {
            for (int y = 0; y < matrix.length; y++) {
                for (int x = 0; x < matrix[0].length; x++) {
                    if (matrix[y][x] == symbol) return new Coordinate(y, x);
                }
            }
            throw new RuntimeException("can't find " + symbol);
        }

        List<Path> cheapestPaths;
        long cheapestPathValue;

        public List<Path> getCheapestPaths() {
            cheapestPaths = new ArrayList<>();
            cheapestPathValue = Long.MAX_VALUE;
            collectCheapestPathsFrom(new Path(startCoordinate, Coordinate.STEP_EAST));
            return cheapestPaths;
        }

        private void collectCheapestPathsFrom(Path previousPath) {

            for (Coordinate vector : Coordinate.VECTORS) {
                Path currentPath = previousPath.step(vector);

                long currentPathValue = currentPath.value();

                if (currentPath.currentCoordinate.equals(endCoordinate)) {
                    //output(currentPath);
                    if (currentPathValue == cheapestPathValue) {
                        cheapestPaths.add(currentPath);
                    } else if (currentPathValue < cheapestPathValue) {
                        cheapestPaths.clear();
                        cheapestPaths.add(currentPath);

                        cheapestPathValue = currentPathValue;
                    }
                } else if (currentPath.isValid(this) && currentPathValue < cheapestPathValue) {

                    DirectedValues directedValues = leastKnownValues[currentPath.currentCoordinate.getYInt()][currentPath.currentCoordinate.getXInt()];

                    Long leastKnownBackwards = directedValues.getValue(vector.negate());
                    boolean goingBackwards = leastKnownBackwards != null && leastKnownBackwards <= currentPathValue;
                    if (!goingBackwards) {
                        Long leastKnownValue = directedValues.getValue(vector);
                        boolean stepsOnBetterPath = leastKnownValue != null && leastKnownValue < currentPathValue;

                        if (!stepsOnBetterPath) {
                            directedValues.setValue(vector, currentPathValue);
                            collectCheapestPathsFrom(currentPath);
                        }
                    }
                }
            }
        }

        public void output(Path path) {
            for (Coordinate coordinate : path.previousCoordinates) {
                Coordinate.set(matrix, coordinate, STEP);
            }
            Output.print(matrix);
            for (Coordinate coordinate : path.previousCoordinates) {
                Coordinate.set(matrix, coordinate, EMPTY);
            }
        }
    }

    private static class Path {
        private static final long STEP_COST = 1;
        private static final long QUARTER_ROTATION_COST = 1_000;

        private final Set<Coordinate> previousCoordinates;
        private long quarterRotations;
        private final Coordinate currentCoordinate;
        private final Coordinate currentVector;

        public Path(Coordinate currentCoordinate, Coordinate startVector) {
            previousCoordinates = new HashSet<>();

            this.currentCoordinate = currentCoordinate;
            this.currentVector = startVector;

            quarterRotations = 0;
        }

        public Path step(Coordinate vector) {

            if (Math.abs(vector.x) > 1 || Math.abs(vector.y) > 1) {
                throw new RuntimeException("invalid step vector " + vector);
            }

            long quarterRotations = Math.max(Math.abs(currentVector.x - vector.x), Math.abs(currentVector.y - vector.y));
            Coordinate newCoordinate = currentCoordinate.add(vector);

            Path newPath = new Path(newCoordinate, vector);

            newPath.previousCoordinates.addAll(previousCoordinates);
            newPath.previousCoordinates.add(currentCoordinate);

            newPath.quarterRotations += this.quarterRotations + quarterRotations;
            return newPath;
        }

        public boolean isValid(Maze maze) {
            boolean withinMatrix = currentCoordinate.isWithinMatix(maze.matrix);
            boolean stepsOnWall = Coordinate.get(maze.matrix, currentCoordinate) == Maze.WALL;

            return withinMatrix && !stepsOnWall;
        }

        public long value() {
            return previousCoordinates.size() * STEP_COST// amount of steps is 1 less than the length of the path, so don't include current
                   + quarterRotations * QUARTER_ROTATION_COST;
        }
    }

    public static void main(String[] args) {

        long beginTimestamp = System.currentTimeMillis();

        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day16/input_second.txt");
        Maze maze = new Maze(matrix);
        List<Path> cheapestPaths = maze.getCheapestPaths();
        
        Set<Coordinate> allCoordinates = new HashSet<>();
        
        for (Path cheapestPath : cheapestPaths) {
            allCoordinates.addAll(cheapestPath.previousCoordinates);
            allCoordinates.add(cheapestPath.currentCoordinate);
        }

        long endTimestamp = System.currentTimeMillis();

        long millisElapsed = endTimestamp - beginTimestamp;

        System.out.println("millisElapsed = " + millisElapsed);

        System.out.println("allCoordinates.size() = " + allCoordinates.size());
    }
}
