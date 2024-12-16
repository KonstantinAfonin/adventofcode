package org.konstantinafonin.adventofcode.year2024.day8;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.UnorderedPair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class First {

    private static final char EMPTY_CELL = '.';

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day8/input_first.txt");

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
                UnorderedPair<Coordinate> antinodes = getAntinodes(pair);

                for (Coordinate antinode : antinodes.elements) {
                    if (antinode.isWithinMatix(matrix)) {
                        matrix[antinode.getYInt()][antinode.getXInt()] = '#';
                        result.add(antinode);
                    }
                }
            }
        }

        System.out.println(result.size());
        Output.print(matrix);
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

    private static UnorderedPair<Coordinate> getAntinodes(UnorderedPair<Coordinate> coordinates) {
        Iterator<Coordinate> iterator = coordinates.elements.iterator();
        Coordinate first = iterator.next();
        Coordinate second = iterator.next();

        long rayY = second.y - first.y;
        long rayX = second.x - first.x;

        Coordinate afterSecond = new Coordinate(second.y + rayY, second.x + rayX);
        Coordinate beforeFirst = new Coordinate(first.y - rayY, first.x - rayX);

        return new UnorderedPair<>(afterSecond, beforeFirst);
    }
}
