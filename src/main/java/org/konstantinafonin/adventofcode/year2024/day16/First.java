package org.konstantinafonin.adventofcode.year2024.day16;

import common.Coordinate;
import common.Output;
import common.Resources;

import java.util.HashSet;
import java.util.Set;

public class First {

    private static class Maze {
        private static final char START = 'S';
        private static final char END = 'E';
        private static final char WALL = '#';
        private static final char EMPTY = '.';
        private static final char STEP = '*';

        private final char[][] matrix;
        private final long[][] lengths;
        private final Coordinate startCoordinate;
        private final Coordinate endCoordinate;

        public Maze(char[][] matrix) {
            this.matrix = matrix;

            startCoordinate = findSymbol(START);
            endCoordinate = findSymbol(END);

            lengths = new long[matrix.length][matrix[0].length];
        }

        private Coordinate findSymbol(char symbol) {
            for (int y = 0; y < matrix.length; y++) {
                for (int x = 0; x < matrix[0].length; x++) {
                    if (matrix[y][x] == symbol) return new Coordinate(y, x);
                }
            }
            throw new RuntimeException("can't find " + symbol);
        }

        public Path getCheapestPath() {
            return getCheapestPath(Long.MAX_VALUE, new Path(startCoordinate, Coordinate.STEP_EAST));
        }

        private Path getCheapestPath(long lowestValueSoFar, Path existingPath) {

            Path cheapest = null;

            for (Coordinate vector : Coordinate.VECTORS) {
                Path newPath = existingPath.step(vector);

                if (newPath.currentCoordinate.equals(endCoordinate)) {
                    return newPath;
                }

                if (newPath.isValid(this) && newPath.value() < lowestValueSoFar) {

                    lengths[newPath.currentCoordinate.getYInt()][newPath.currentCoordinate.getXInt()] = newPath.value();

                    Path cheapestPathFromNew = getCheapestPath(lowestValueSoFar, newPath);
                    if (cheapestPathFromNew != null) {
                        cheapest = cheapestPathFromNew;
                        lowestValueSoFar = cheapest.value();
                    }
                }
            }

            return cheapest;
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
            long valueInMaze = maze.lengths[currentCoordinate.getYInt()][currentCoordinate.getXInt()];
            boolean stepsOnBetterPath = valueInMaze != 0 && valueInMaze <= value();
            boolean withinMatrix = currentCoordinate.isWithinMatix(maze.matrix);
            boolean stepsOnWall = Coordinate.get(maze.matrix, currentCoordinate) == Maze.WALL;

            return !stepsOnBetterPath && withinMatrix && !stepsOnWall;
        }

        public long value() {
            return previousCoordinates.size() * STEP_COST// amount of steps is 1 less than the length of the path, so don't include current
                   + quarterRotations * QUARTER_ROTATION_COST;
        }
    }

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day16/input_first.txt");
        Maze maze = new Maze(matrix);
        Path cheapestPath = maze.getCheapestPath();

        System.out.println("cheapestPath.value() = " + cheapestPath.value());
        maze.output(cheapestPath);
    }
}
