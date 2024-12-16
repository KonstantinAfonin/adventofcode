package org.konstantinafonin.adventofcode.year2024.day3;

import common.Resources;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class First {

    private static final Pattern PATTERN_EXPRESSION = Pattern.compile("mul\\(\\d{1,3},\\d{1,3}\\)");
    private static final Pattern PATTERN_NUMBER = Pattern.compile("\\d+");

    private static List<String> findMatchingSubstrings(String input, Pattern pattern) {
        List<String> result = new ArrayList<>();

        Matcher matcher = pattern.matcher(input);
        while (matcher.find()) {
            result.add(matcher.group(0));
        }
        return result;
    }

    public static void main(String[] args) {

        String line = new String(Resources.readBytes("adventofcode/year2024/day3/input_first.txt"));

        List<String> expressions = findMatchingSubstrings(line, PATTERN_EXPRESSION);

        BigInteger result = BigInteger.ZERO;

        for (String expression : expressions) {
            List<String> numbers = findMatchingSubstrings(expression, PATTERN_NUMBER);
            result = result.add(BigInteger.valueOf(Long.parseLong(numbers.get(0)) * Long.parseLong(numbers.get(1))));
        }

        System.out.println(result);

    }
}
