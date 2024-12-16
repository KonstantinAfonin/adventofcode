package org.konstantinafonin.adventofcode.year2024.day1;

import common.Resources;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class Second {
    public static void main(String[] args) {
        List<Integer> leftNumbers = new ArrayList<>();
        Map<Integer, Integer> rightNumbers = new HashMap<>();

        String[] lines = Resources.readLines("adventofcode/year2024/day1/input_second.txt");

        for (String line : lines) {
            String[] splitted = line.split("\\s+");
            leftNumbers.add(Integer.valueOf(splitted[0]));
            int rightNumber = Integer.valueOf(splitted[1]);
            rightNumbers.putIfAbsent(rightNumber, 0);
            rightNumbers.put(rightNumber, rightNumbers.get(rightNumber) + 1);
        }

        System.out.println(leftNumbers.size());
        System.out.println(leftNumbers);
        System.out.println(rightNumbers.size());
        System.out.println(rightNumbers);

        long result = 0;

        for (int leftNumber : leftNumbers) {
            Integer factor = rightNumbers.get(leftNumber);
            if (factor == null) factor = 0;
            result += (long) leftNumber * factor;
        }

        System.out.println(result);

//        Iterator<Integer> leftIterator = leftNumbers.iterator();
//        Iterator<Integer> rightIterator = rightNumbers.iterator();
//
//        long result = 0;
//
//        for (int i = 0; i < rightNumbers.size(); i++) {
//            result += Math.abs(leftIterator.next() - rightIterator.next());
//        }
//
//        System.out.println(result);

    }
}
