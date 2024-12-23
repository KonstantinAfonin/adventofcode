package org.konstantinafonin.adventofcode.year2024.day21.second;

import common.Resources;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Second {

    private static final int INTERMEDIATE_ROBOTS_NUMBER = 25;

    public static void main(String[] args) throws Exception {
        String[] lines = Resources.readLines("adventofcode/year2024/day21/input_second.txt");
        System.out.println("Arrays.asList(lines) = " + Arrays.asList(lines));

        long result = 0;

        Robot currentRobot = null;

        for (int i = INTERMEDIATE_ROBOTS_NUMBER; i > 0; i--) {
            currentRobot = new Robot(Keypad.directionalKeypad(), currentRobot, i);
        }
        Robot robotAtTheDoor = new Robot(Keypad.numericKeypad(), currentRobot, 0);

        for (String code : lines) {
            long numericPart = numericPart(code);

            StatisticatedSequence shortestSequence = robotAtTheDoor.getShortestDirectionalSequence(new StatisticatedSequence(code));

            System.out.println("code = " + code);
            System.out.println("numericPart = " + numericPart);
            long shortestSequenceLengh = shortestSequence.length();
            System.out.println("shortestSequenceLengh = " + shortestSequenceLengh);

            result += shortestSequenceLengh * numericPart;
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
