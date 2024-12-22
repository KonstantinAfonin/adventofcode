package org.konstantinafonin.adventofcode.year2024.day21.second;

import common.Coordinate;
import common.Resources;

import java.util.Arrays;

public class Keypad {

    public static final char GAP = 'G';
    public static final char A = 'A';

    private static final String NUMERIC_KEYPAD = """
            789
            456
            123
            G0A""";

    private static final String DIRECTIONAL_KEYPAD = """
            G^A
            <v>""";

    private static char[][] asCharMatrix(String string) {
        return Resources.asCharMatrix(Arrays.stream(string.split("\n")).map(String::trim).toArray(String[]::new));
    }

    public final char[][] matrix;
    public final Coordinate initialCoordinate;

    public Keypad(char[][] matrix, Coordinate initialCoordinate) {
        this.matrix = matrix;
        this.initialCoordinate = initialCoordinate;
    }

    public static Keypad numericKeypad() {

        return new Keypad(asCharMatrix(NUMERIC_KEYPAD), new Coordinate(3, 2));
    }

    public static Keypad directionalKeypad() {
        return new Keypad(asCharMatrix(DIRECTIONAL_KEYPAD), new Coordinate(0, 2));
    }
}
