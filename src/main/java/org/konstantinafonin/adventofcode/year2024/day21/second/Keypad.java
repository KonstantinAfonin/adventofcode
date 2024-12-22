package org.konstantinafonin.adventofcode.year2024.day21.second;

import common.CharMatrix;
import common.Coordinate;
import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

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

    private static final Map<Coordinate, Character> VECTOR_TO_DIRECTIONAL_BUTTON = Map.of(
            Coordinate.STEP_NORTH, '^',
            Coordinate.STEP_EAST, '>',
            Coordinate.STEP_SOUTH, 'v',
            Coordinate.STEP_WEST, '<'
    );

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

    // TODO -- cache can be introduced here
    public static List<String> getPushDirectionalSequences(Keypad keypad, char moveFromChar, char pushAtChar) {

        Coordinate moveFrom = CharMatrix.findSymbol(keypad.matrix, moveFromChar);
        Coordinate pushAt = CharMatrix.findSymbol(keypad.matrix, pushAtChar);

        if (moveFrom.equals(pushAt)) {
            return Collections.singletonList("A");
        }

        return getPushDirectionalSequences(keypad, moveFrom, pushAt, "");
    }

    public static List<String> getPushDirectionalSequences(Keypad keypad, Coordinate currentCoordinate, Coordinate pushCoordinate, String resultSoFar) {

        List<String> result = new ArrayList<>();
        int currentDistance = currentCoordinate.distance(pushCoordinate);

        for (Coordinate step : Coordinate.VECTORS) {

            String resultWithStep = resultSoFar + VECTOR_TO_DIRECTIONAL_BUTTON.get(step);

            Coordinate withStep = currentCoordinate.add(step);

            if (withStep.equals(pushCoordinate)) {
                return Collections.singletonList(resultWithStep + Keypad.A);
            }

            int newDistance = withStep.distance(pushCoordinate);

            if (withStep.isWithinMatix(keypad.matrix) &&
                !(Coordinate.get(keypad.matrix, withStep) == Keypad.GAP) &&
                newDistance < currentDistance
            ) {
                result.addAll(getPushDirectionalSequences(keypad, withStep, pushCoordinate, resultWithStep));
            }
        }

        return result;
    }
}
