package org.konstantinafonin.adventofcode.year2024.day21.second;

import common.CharMatrix;
import common.Coordinate;
import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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

    private static final String NUMERIC_TYPE = "NUMERIC";
    private static final String DIRECTIONAL_TYPE = "DIRECTIONAL";

    private static char[][] asCharMatrix(String string) {
        return Resources.asCharMatrix(Arrays.stream(string.split("\n")).map(String::trim).toArray(String[]::new));
    }

    public final char[][] matrix;
    public final String type;

    public Keypad(char[][] matrix, String type) {
        this.matrix = matrix;
        this.type = type;
    }

    public static Keypad numericKeypad() {
        return new Keypad(asCharMatrix(NUMERIC_KEYPAD), NUMERIC_TYPE);
    }

    public static Keypad directionalKeypad() {
        return new Keypad(asCharMatrix(DIRECTIONAL_KEYPAD), DIRECTIONAL_TYPE);
    }


    public static final Map<String, Set<String>> DIRECTIONAL_SEQUENCES_CACHE = new HashMap<>();

    public static Set<String> getPushDirectionalSequences(Keypad keypad, char moveFromChar, char pushAtChar) {

        String key = keypad.type + "-" + moveFromChar + "-" + pushAtChar;

        if (DIRECTIONAL_SEQUENCES_CACHE.containsKey(key)) {
            return DIRECTIONAL_SEQUENCES_CACHE.get(key);
        }

        Coordinate moveFrom = CharMatrix.findSymbol(keypad.matrix, moveFromChar);
        Coordinate pushAt = CharMatrix.findSymbol(keypad.matrix, pushAtChar);

        Set<String> result;

        if (moveFrom.equals(pushAt)) {
            result = Collections.singleton("A");
        } else {
            result = getPushDirectionalSequences(keypad, moveFrom, pushAt, "");
        }

        DIRECTIONAL_SEQUENCES_CACHE.put(key, result);

        return result;
    }

    public static Set<String> getPushDirectionalSequences(Keypad keypad, Coordinate currentCoordinate, Coordinate pushCoordinate, String resultSoFar) {

        Set<String> result = new HashSet<>();
        int currentDistance = currentCoordinate.distance(pushCoordinate);

        for (Coordinate step : Coordinate.VECTORS) {

            String resultWithStep = resultSoFar + VECTOR_TO_DIRECTIONAL_BUTTON.get(step);

            Coordinate withStep = currentCoordinate.add(step);

            if (withStep.equals(pushCoordinate)) {
                return Collections.singleton(resultWithStep + Keypad.A);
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
