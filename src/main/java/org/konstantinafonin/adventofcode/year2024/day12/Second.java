package org.konstantinafonin.adventofcode.year2024.day12;

import common.Coordinate;
import common.Resources;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Second {

    private static class DirectedCoordinate {
        final Coordinate vector;
        final Coordinate coordinate;

        public DirectedCoordinate(Coordinate coordinate, final Coordinate vector) {
            this.vector = vector;
            this.coordinate = coordinate;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof DirectedCoordinate that)) return false;
            return Objects.equals(vector, that.vector) && Objects.equals(coordinate, that.coordinate);
        }

        @Override
        public int hashCode() {
            return Objects.hash(vector, coordinate);
        }

        @Override
        public String toString() {
            return "DirectedCoordinate{" +
                   "vector=" + vector +
                   ", coordinate=" + coordinate +
                   '}';
        }
    }

    private static final char EMPTY_CELL = '.';
    private static final char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day12/input_second.txt");

    private static final List<DirectedCoordinate> perimeter = new ArrayList<>();
    private static long square = 0;
    private static final List<Coordinate> visitedCoordinates = new ArrayList<>();

    private static void addToSquare(Coordinate coordinate) {
        square++;
        visitedCoordinates.add(coordinate);
        char currentCell = getCell(coordinate);

        for (Coordinate vector : Coordinate.VECTORS) {
            Coordinate stepAside = coordinate.add(vector);
            if (!stepAside.isWithinMatix(matrix) ||
                getCell(stepAside) == EMPTY_CELL && !visitedCoordinates.contains(stepAside) ||
                getCell(stepAside) != EMPTY_CELL && getCell(stepAside) != currentCell) {
                perimeter.add(new DirectedCoordinate(stepAside, vector));
            } else {
                if (!visitedCoordinates.contains(stepAside)) addToSquare(stepAside);
            }
        }

        matrix[coordinate.getYInt()][coordinate.getXInt()] = EMPTY_CELL;
    }

    private static char getCell(Coordinate coordinate) {
        return matrix[coordinate.getYInt()][coordinate.getXInt()];
    }

    private static class Side {
        private final List<DirectedCoordinate> coordinates;

        public Side(DirectedCoordinate first) {
            coordinates = new ArrayList<>();
            coordinates.add(first);
        }

        @Override
        public String toString() {
            return "Side{" +
                   "coordinates=" + coordinates +
                   '}';
        }

        public boolean attachIfPossible(DirectedCoordinate coordinate) {
            if (coordinates.contains(coordinate) || coordinates.get(0).vector != coordinate.vector) {
                return false;
            }

            DirectedCoordinate firstInLine = coordinates.get(0);
            DirectedCoordinate lastInLine = coordinates.get(coordinates.size() - 1);

            int distanceFromFirst = distance(firstInLine, coordinate);
            int distanceFromLast = distance(lastInLine, coordinate);

            if (coordinates.size() == 1) {
                if (distanceFromFirst == 1) {
                    if (coordinate.coordinate.x > firstInLine.coordinate.x || coordinate.coordinate.y > firstInLine.coordinate.y) {
                        coordinates.add(coordinate);
                    } else {
                        coordinates.add(0, coordinate);
                    }
                    return true;
                }
            }
            if (distanceFromFirst == 1) {
                coordinates.add(0, coordinate);
                return true;
            } else if (distanceFromLast == 1) {
                coordinates.add(coordinate);
                return true;
            }
            return false;
        }

    }

    private static List<Side> getSides(List<DirectedCoordinate> perimeter) {
        perimeter = new ArrayList<>(perimeter);
        List<Side> result = new ArrayList<>();

        while (perimeter.size() != 0) {
            Side side = new Side(perimeter.remove(0));
            result.add(side);

            // attach as much as possible to a side
            boolean attached;
            do {
                attached = false;
                for (DirectedCoordinate currentCoordinate : perimeter) {
                    if (side.attachIfPossible(currentCoordinate)) {
                        perimeter.remove(currentCoordinate);
                        attached = true;
                        break;
                    }
                }
            } while (attached);
        }

        return result;
    }

    private static int distance(DirectedCoordinate first, DirectedCoordinate second) {
        return first.coordinate.distance(second.coordinate);
    }

    public static void main(String[] args) {
        BigInteger resultSides = BigInteger.ZERO;
        BigInteger resultPerimeters = BigInteger.ZERO;

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (matrix[y][x] != EMPTY_CELL) {
                    Coordinate coordinate = new Coordinate(y, x);

                    addToSquare(coordinate);

                    List<Side> sides = getSides(perimeter);

                    long numberToAddSides = sides.size() * square;
                    long numberToAddPerimeters = perimeter.size() * square;
                    resultSides = resultSides.add(BigInteger.valueOf(numberToAddSides));
                    resultPerimeters = resultPerimeters.add(BigInteger.valueOf(numberToAddPerimeters));

                    perimeter.clear();
                    square = 0;
                    visitedCoordinates.clear();
                }
            }
        }

        System.out.println("resultSides = " + resultSides);
        System.out.println("resultPerimeters = " + resultPerimeters);
    }
}
