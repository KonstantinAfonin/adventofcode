package org.konstantinafonin.adventofcode.year2024.day8;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.SimpleMath;
import common.UnorderedPair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Second {

    private static final char EMPTY_CELL = '.';

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day8/input_second.txt");

        Map<Character, List<Coordinate>> letterToCoordinates = new HashMap<>();

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                char currentCharacter = matrix[y][x];
                if (currentCharacter != EMPTY_CELL) {
                    letterToCoordinates.computeIfAbsent(currentCharacter, (key) -> new ArrayList<>());
                    letterToCoordinates.get(currentCharacter).add(new Coordinate(y, x));
                }
            }
        }

        Set<Coordinate> result = new HashSet<>();

        for (char character : letterToCoordinates.keySet()) {
            List<Coordinate> coordinatesList = letterToCoordinates.get(character);

            List<UnorderedPair<Coordinate>> pairs = getPairs(coordinatesList);

            for (UnorderedPair<Coordinate> pair : pairs) {
                Set<Coordinate> antinodes = getAntinodes(pair, matrix);

                for (Coordinate antinode : antinodes) {
                    matrix[antinode.getYInt()][antinode.getXInt()] = '#';
                    result.add(antinode);
                }

                Output.print(matrix);
                System.out.println();
            }
        }

        System.out.println(result.size());
    }

    private static <T> List<UnorderedPair<T>> getPairs(List<T> coordinates) {

        List<UnorderedPair<T>> result = new ArrayList<>();

        for (int left = 0; left <= coordinates.size() - 2; left++) {
            for (int right = left + 1; right < coordinates.size(); right++) {
                result.add(new UnorderedPair<>(coordinates.get(left), coordinates.get(right)));
            }
        }

        return result;
    }

    private static Set<Coordinate> getAntinodes(UnorderedPair<Coordinate> coordinates, char[][] matrix) {

        Iterator<Coordinate> iterator = coordinates.elements.iterator();
        Coordinate first = iterator.next();
        Coordinate second = iterator.next();

        Coordinate vectorTowardsSecond = vectorToSecond(first, second);

        Set<Coordinate> result = new HashSet<>();

        Coordinate currentCoordinate = first;

        while (currentCoordinate.isWithinMatix(matrix)) {
            result.add(currentCoordinate);
            currentCoordinate = currentCoordinate.add(vectorTowardsSecond);
        }

        currentCoordinate = first;
        vectorTowardsSecond = new Coordinate(vectorTowardsSecond.y * -1, vectorTowardsSecond.x * -1);

        while (currentCoordinate.isWithinMatix(matrix)) {
            result.add(currentCoordinate);
            currentCoordinate = currentCoordinate.add(vectorTowardsSecond);
        }

        return result;
    }

    private static Coordinate vectorToSecond(Coordinate first, Coordinate second) {
        if (first.x == second.x) {
            return new Coordinate(second.y > first.y ? 1 : -1, 0);
        } else if (first.y == second.y) {
            return new Coordinate(0, second.x > first.x ? 1 : -1);
        } else {
            long diffX = second.x - first.x;
            long diffY = second.y - first.y;
            if (diffX % diffY == 0) {
                return new Coordinate(SimpleMath.signum((int)diffY), SimpleMath.signum((int)diffX) * Math.abs(diffX / diffY));
            } else if (diffY % diffX == 0) {
                return new Coordinate(SimpleMath.signum((int)diffY) * Math.abs(diffY / diffX), SimpleMath.signum((int)diffX));
            } else {
                return new Coordinate(diffY, diffX);
            }
        }
    }
}
