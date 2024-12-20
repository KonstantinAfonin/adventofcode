package org.konstantinafonin.adventofcode.year2024.day19;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Second {
    public static void main(String[] args) throws Exception {
        String[] splitted = new String(Resources.readBytes("adventofcode/year2024/day19/input_second.txt")).split("\n\n");

        List<String> towels = Arrays.stream(splitted[0].split(",")).map(String::trim).toList();

        List<String> patterns = Arrays.stream(splitted[1].split("\n")).map(String::trim).toList();

        long result = 0;

        for (String pattern : patterns) {
            long combinations = combinationsFrom(pattern, towels, new HashMap<>());
            System.out.printf("%s combinations for %s\n", combinations, pattern);
            result += combinations;
        }

        System.out.println("result = " + result);
    }

    private static List<String> getCandidates(String pattern, List<String> towels) {
        List<String> result = new ArrayList<>();

        for (String towel : towels) {
            if (pattern.contains(towel)) {
                result.add(towel);
            }
        }

        return result;
    }


    private static long combinationsFrom(String pattern, List<String> towels, Map<String, Long> knownResults) {

        Long knownResult = knownResults.get(pattern);
        if (knownResult != null) {
            return knownResult;
        }

        List<String> candidates = getCandidates(pattern, towels);
        //System.out.println("candidates.size() = " + candidates.size());

        long result = 0;

        //System.out.printf("checking for %s\n", pattern);

        for (String towel : candidates) {
            if (pattern.equals(towel)) {
                result += 1;
            } else if (pattern.startsWith(towel)) {
                String rest = pattern.substring(towel.length());
                long combinationsRest = combinationsFrom(rest, candidates, knownResults);

                result += combinationsRest;
            }
        }

        //System.out.println("non-zero result = " + result + " for " + pattern);
        knownResults.put(pattern, result);

        return result;
    }

}
