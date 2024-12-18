package org.konstantinafonin.adventofcode.year2024.day16;

import common.Coordinate;
import common.Resources;
import common.maze.Maze;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Second {


    private static class Path extends common.maze.Path {
        private static final long STEP_COST = 1;
        private static final long QUARTER_ROTATION_COST = 1_000;

        public Path(Coordinate currentCoordinate) {
            super(currentCoordinate, Coordinate.STEP_EAST);
        }

        public Path(Coordinate currentCoordinate, Coordinate vector) {
            super(currentCoordinate, vector);
        }


        public long value() {
            return previousCoordinates.size() * STEP_COST// amount of steps is 1 less than the length of the path, so don't include current
                   + quarterRotations * QUARTER_ROTATION_COST;
        }

        @Override
        public common.maze.Path newPath(Coordinate newCoordinate, Coordinate vector) {
            return new Path(newCoordinate, vector);
        }
    }

    public static void main(String[] args) {

        long beginTimestamp = System.currentTimeMillis();

        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day16/input_second.txt");
        Maze<Path> maze = new Maze<>(matrix);
        List<Path> cheapestPaths = maze.getCheapestPaths(Path::new);
        
        Set<Coordinate> allCoordinates = new HashSet<>();
        
        for (common.maze.Path cheapestPath : cheapestPaths) {
            allCoordinates.addAll(cheapestPath.previousCoordinates);
            allCoordinates.add(cheapestPath.currentCoordinate);
        }

        long endTimestamp = System.currentTimeMillis();

        long millisElapsed = endTimestamp - beginTimestamp;

        System.out.println("millisElapsed = " + millisElapsed);

        System.out.println("allCoordinates.size() = " + allCoordinates.size());
    }
}
