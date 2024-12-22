package common.maze;

import common.Coordinate;

import java.util.HashMap;
import java.util.Map;

import static common.CharMatrix.findSymbol;

public class MazeUtils {

    public static final char START = 'S';
    public static final char END = 'E';
    public static final char WALL = '#';
    public static final char EMPTY = '.';

    public static Map<Coordinate, Long> calculateShortestDistances(char[][] matrix, Coordinate startCoordinate, Coordinate endCoordinate) {
        Map<Coordinate, Long> shortestDistances = new HashMap<>();
        shortestDistances.put(startCoordinate, 0L);
        calculateShortestDistancesFrom(matrix, startCoordinate, endCoordinate, shortestDistances);
        return shortestDistances;
    }

    private static void calculateShortestDistancesFrom(char[][] matrix, Coordinate coordinate, Coordinate endCoordinate, Map<Coordinate, Long> shortestDistances) {

        long currentDistance = shortestDistances.get(coordinate);

        for (Coordinate vector : Coordinate.VECTORS) {

            long distanceWithStep = currentDistance + 1;

            Coordinate withStep = coordinate.add(vector);

            boolean foundShorterDistance = !shortestDistances.containsKey(withStep) || shortestDistances.get(withStep) > distanceWithStep;

            if (isValidStep(matrix, withStep) && foundShorterDistance) {
                shortestDistances.put(withStep, distanceWithStep);
                if (!endCoordinate.equals(withStep)) {
                    calculateShortestDistancesFrom(matrix, withStep, endCoordinate, shortestDistances);
                }
            }
        }
    }

    private static boolean isValidStep(char[][] matrix, Coordinate coordinate) {
        return coordinate.isWithinMatix(matrix) && Coordinate.get(matrix, coordinate) != MazeUtils.WALL;
    }


    public static Coordinate findStart(char[][] matrix) {
        return findSymbol(matrix, START);
    }

    public static Coordinate findEnd(char[][] matrix) {
        return findSymbol(matrix, END);
    }

}
