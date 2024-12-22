package org.konstantinafonin.adventofcode.year2024.day21.first;

import common.CharMatrix;
import common.Coordinate;
import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class First {

    static class Keypad {

        private static final char GAP = 'G';
        private static final char A = 'A';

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

        private final char[][] matrix;
        private final Coordinate initialCoordinate;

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

    static class Robot {
        private final Keypad observableKeypad;
        private Coordinate armCoordinate;
        private final Robot controllingRobot;

        public Robot(Keypad observableKeypad, Robot controllingRobot) {
            this.observableKeypad = observableKeypad;
            armCoordinate = observableKeypad.initialCoordinate;
            this.controllingRobot = controllingRobot;
        }

        public List<String> getShortestButtonSequences(String observingKeypadSequence) {

            List<String> result = new ArrayList<>();

            Coordinate from = observableKeypad.initialCoordinate;

            for (int i = 0; i < observingKeypadSequence.length(); i++) {
                char toChar = observingKeypadSequence.charAt(i);
                Coordinate to = CharMatrix.findSymbol(observableKeypad.matrix, toChar);

                List<String> pushOptions = getPushOptions(from, to);

                if (result.isEmpty()) {
                    result.addAll(pushOptions);
                } else {

                    List<String> newResult = new ArrayList<>();

                    for (String sequenceFromResult : result) {
                        for (String pushOption : pushOptions) {
                            newResult.add(sequenceFromResult + pushOption);
                        }
                    }

                    result.clear();
                    result.addAll(newResult);
                }

                from = to;
            }

            if (controllingRobot != null) {
                List<String> controllingRobotResults = new ArrayList<>();

                for (String sequenceFromResult : result) {
                    controllingRobotResults.addAll(controllingRobot.getShortestButtonSequences(sequenceFromResult));
                }

                result = controllingRobotResults;
            }

            result.sort(Comparator.comparingInt(String::length));

            int currentShortestResult = Integer.MAX_VALUE;

            int truncateFrom = result.size();

            for (int i = 0; i < result.size(); i++) {
                int currentLength = result.get(i).length();
                if (currentLength > currentShortestResult) {
                    truncateFrom = i;
                } else {
                    currentShortestResult = currentLength;
                }
            }

            return result.subList(0, truncateFrom);
        }

        private static final Map<Coordinate, Character> VECTOR_TO_BUTTON = Map.of(
                Coordinate.STEP_NORTH, '^',
                Coordinate.STEP_EAST, '>',
                Coordinate.STEP_SOUTH, 'v',
                Coordinate.STEP_WEST, '<'
        );

        private List<String> getPushOptions(Coordinate from, Coordinate to) {

            if (from.equals(to)) {
                return Collections.singletonList("A");
            }

            return getPushOptions(from, to, "");
        }

        private List<String> getPushOptions(Coordinate currentCoordinate, Coordinate pushCoordinate, String resultSoFar) {

            List<String> result = new ArrayList<>();
            int currentDistance = currentCoordinate.distance(pushCoordinate);

            for (Coordinate step : Coordinate.VECTORS) {

                String resultWithStep = resultSoFar + VECTOR_TO_BUTTON.get(step);

                Coordinate withStep = currentCoordinate.add(step);

                if (withStep.equals(pushCoordinate)) {
                    return Collections.singletonList(resultWithStep + Keypad.A);
                }

                int newDistance = withStep.distance(pushCoordinate);

                if (withStep.isWithinMatix(observableKeypad.matrix) &&
                    !(Coordinate.get(observableKeypad.matrix, withStep) == Keypad.GAP) &&
                    newDistance < currentDistance
                ) {
                    result.addAll(getPushOptions(withStep, pushCoordinate, resultWithStep));
                }
            }

            return result;
        }

    }


    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day21/input_first.txt");
        System.out.println("Arrays.asList(lines) = " + Arrays.asList(lines));

        long result = 0;

        Robot robotInCold = new Robot(Keypad.directionalKeypad(), null);
        Robot robotInHighRadiation = new Robot(Keypad.directionalKeypad(), robotInCold);
        Robot robotAtTheDoor = new Robot(Keypad.numericKeypad(), robotInHighRadiation);

        for (String code : lines) {
            long numericPart = numericPart(code);

            List<String> shortestSequences = robotAtTheDoor.getShortestButtonSequences(code);

            System.out.println("code = " + code);
            System.out.println("numericPart = " + numericPart);

            result += shortestSequences.get(0).length() * numericPart;
        }

        System.out.println("result = " + result);
    }

    private static final Pattern NUMERIC_PART = Pattern.compile("0*(\\d+)A");
    private static long numericPart(String code) {
        Matcher matcher = NUMERIC_PART.matcher(code);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        throw new RuntimeException(String.format("can't find numeric part of %s", code));
    }
    
}
