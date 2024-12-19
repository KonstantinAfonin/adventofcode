package org.konstantinafonin.adventofcode.year2024.day19;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class First {
    public static void main(String[] args) throws Exception {
        String[] splitted = new String(Resources.readBytes("adventofcode/year2024/day19/input_first.txt")).split("\n\n");

        List<String> towels = Arrays.stream(splitted[0].split(",")).map(String::trim).toList();

        List<String> patterns = Arrays.stream(splitted[1].split("\n")).map(String::trim).toList();

        long result = 0;

        for (String pattern : patterns) {
            if (canCombine(pattern, towels, new ArrayList<>())) {
                System.out.println("can combine " + pattern);
                result++;
            }

//            System.out.println("getCandidates(pattern, towels).size() = " + getCandidates(pattern, towels).size());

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



    private static boolean canCombine(String pattern, List<String> towels, List<String> knownFailures) throws Exception {

        if (knownFailures.contains(pattern)) {
            return false;
        }

        //System.out.println("trying for " + pattern);

        List<String> candidates = getCandidates(pattern, towels);
//        System.out.println("pattern = " + pattern);
//        System.out.println("candidates.size() = " + candidates.size());


        //System.out.println("candidates.size() = " + candidates.size());

        for (String towel : candidates) {

            if (pattern.equals(towel)) {
                return true;
            } else if (pattern.startsWith(towel)) {
                String rest = pattern.substring(towel.length());
                //System.out.println("starts with " + towel + " trying for " + rest);
                boolean canCombineRest = canCombine(rest, candidates, knownFailures);
                if (canCombineRest) {
                    return true;
                }
            }
        }

        knownFailures.add(pattern);

        return false;
    }

}
