package org.konstantinafonin.adventofcode.year2024.day1;

import common.Resources;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class First {
    public static void main(String[] args) {
        List<Integer> leftNumbers = new ArrayList<>();
        List<Integer> rightNumbers = new ArrayList<>();

        String[] lines = Resources.readLines("adventofcode/year2024/day1/input_first.txt");

        for (String line : lines) {
            String[] splitted = line.split("\\s+");
            leftNumbers.add(Integer.valueOf(splitted[0]));
            rightNumbers.add(Integer.valueOf(splitted[1]));
        }

        Collections.sort(leftNumbers);
        Collections.sort(rightNumbers);

        System.out.println(leftNumbers.size());
        System.out.println(leftNumbers);
        System.out.println(rightNumbers.size());
        System.out.println(rightNumbers);

        Iterator<Integer> leftIterator = leftNumbers.iterator();
        Iterator<Integer> rightIterator = rightNumbers.iterator();

        long result = 0;

        for (int i = 0; i < rightNumbers.size(); i++) {
            result += Math.abs(leftIterator.next() - rightIterator.next());
        }

        System.out.println(result);

    }
}
