package org.konstantinafonin.adventofcode.year2024.day5;

import common.Resources;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class First {
    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day5/input_first.txt");

        int lineNumber = 0;

        Map<String, Set<String>> pagesAfter = new HashMap<>();

        for (;lines[lineNumber].length() != 0;lineNumber++) {
            String[] splitted = lines[lineNumber].split("\\|");
            String before = splitted[0].trim();
            pagesAfter.computeIfAbsent(before, (key) -> new HashSet<>());
            String after = splitted[1].trim();
            pagesAfter.get(before).add(after);
        }

        long result = 0;

        for (lineNumber++;lineNumber < lines.length; lineNumber++) {

            String[] elements = lines[lineNumber].split(",");

            Set<String> pagesBeforeCurrent = new HashSet<>();

            boolean properPageList = true;

            for (String element : elements) {

                String pageNumber = element.trim();

                Set<String> pagesAfterCurrent = pagesAfter.get(pageNumber);

                if (pagesAfterCurrent != null && intersect(pagesAfterCurrent, pagesBeforeCurrent)) {
                    properPageList = false;
                    break;
                }

                pagesBeforeCurrent.add(pageNumber);
            }

            if (properPageList) {
                int pageListValue = Integer.parseInt(elements[elements.length / 2].trim());
                result += pageListValue;
            }
        }

        System.out.println(result);
    }

    private static boolean intersect(Set<String> first, Set<String> second) {
        for (String firstElement : first) {
            if (second.contains(firstElement)) return true;
        }

        return false;
    }
}
