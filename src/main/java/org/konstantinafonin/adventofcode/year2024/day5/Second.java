package org.konstantinafonin.adventofcode.year2024.day5;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Second {
    public static void main(String[] args) {

        String[] lines = Resources.readLines("adventofcode/year2024/day5/input_second.txt");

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

                if (pagesAfterCurrent != null && intersect(pagesAfterCurrent, pagesBeforeCurrent).size() > 0) {
                    properPageList = false;
                    break;
                }

                pagesBeforeCurrent.add(pageNumber);
            }

            if (!properPageList) {
                List<String> properlyOrderedElements = orderProperly(elements, pagesAfter);

                System.out.println(properlyOrderedElements);

                int pageListValue = Integer.parseInt(properlyOrderedElements.get(properlyOrderedElements.size() / 2).trim());
                result += pageListValue;
            }
        }

        System.out.println(result);
    }

    private static List<String> orderProperly(String[] pageNumbers, Map<String, Set<String>> pagesAfter) {

        List<String> result = new ArrayList<>(Arrays.asList(pageNumbers));

        boolean mutated;

        do {
            mutated = false;

            Map<String, Integer> pagesBefore = new HashMap<>();

            for (int i = 0; i < result.size(); i++) {

                String pageNumber = result.get(i);

                Set<String> pagesAfterCurrent = pagesAfter.get(pageNumber);
                if (pagesAfterCurrent == null) pagesAfterCurrent = Collections.emptySet();
                Set<String> intersection = intersect(pagesBefore.keySet(), pagesAfterCurrent);
                if (intersection.size() > 0) {
                    TreeSet<Integer> orderedPositions = new TreeSet<>();
                    for (String pageInIntersection : intersection) {
                        orderedPositions.add(pagesBefore.get(pageInIntersection));
                    }

                    moveOver(result, i, orderedPositions.first());

                    mutated = true;
                    break;
                } else {
                    pagesBefore.put(pageNumber, i);
                }
            }

        } while (mutated);

        return result;
    }

    private static void moveOver(List<String> list, int fromPosition, int toPosition) {
        String element = list.remove(fromPosition);
        list.add(toPosition, element);
    }

    private static Set<String> intersect(Set<String> first, Set<String> second) {
        Set<String> result = new HashSet<>();

        for (String firstElement : first) {
            if (second.contains(firstElement)) result.add(firstElement);
        }

        return result;
    }
}