package org.konstantinafonin.adventofcode.year2024.day25;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class First {
    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day25/input_first.txt"));
        String[] elements = line.split("\n\n");
        System.out.println(elements.length);

        List<List<Long>> keys = new ArrayList<>();
        List<List<Long>> locks = new ArrayList<>();

        for (String element : elements) {
            String[] lines = element.split("\n");
            if (lines[0].equals("#####")) {
                keys.add(readKey(lines));
                // key
            } else {
                // lock
                locks.add(readLock(lines));
            }
        }

        System.out.println(keys);
        System.out.println(locks);

        long result = 0;
        for (List<Long> key : keys) {
            for (List<Long> lock : locks) {
                if (fits(key, lock)) {
                    System.out.println(key + " fits " + lock);
                    result++;
                }
            }
        }

        System.out.println("result = " + result);
    }

    private static boolean fits(List<Long> key, List<Long> lock) {
        for (int i = 0; i < 5; i++) {
            if (key.get(i) + lock.get(i) > 5) {
                return false;
            }
        }
        return true;
    }

    private static List<Long> readKey(String[] lines) {
        Long[] resultArray = new Long[5];
        Arrays.fill(resultArray, 0L);

        for (int i = 1; i < lines.length; i++) {
            for (int charNum = 0; charNum < 5; charNum++) {
                if (lines[i].charAt(charNum) == '#') {
                    resultArray[charNum] = resultArray[charNum] + 1;
                }
            }
        }

        return Arrays.asList(resultArray);
    }

    private static List<Long> readLock(String[] lines) {
        Long[] resultArray = new Long[5];
        Arrays.fill(resultArray, 0L);

        for (int i = 0; i < lines.length - 1; i++) {
            for (int charNum = 0; charNum < 5; charNum++) {
                if (lines[i].charAt(charNum) == '#') {
                    resultArray[charNum] = resultArray[charNum] + 1;
                }
            }
        }

        return Arrays.asList(resultArray);
    }

}
