package org.konstantinafonin.adventofcode.year2024.day2;

import common.Resources;

public class First {
    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day2/input_first.txt");

        long result = 0;

        for (String line : lines) {
            String[] numberStrings = line.trim().split("\\s+");
            Long lastNumber = null;

            Boolean sequenceTrend = null;
            boolean isValidSequence = true;

            for (int i = 0; i < numberStrings.length && isValidSequence; i++) {
                long currentNumber = Long.parseLong(numberStrings[i].trim());

                if (lastNumber != null) {
                    long difference = currentNumber - lastNumber;
                    long absDifference = Math.abs(difference);
                    if (absDifference < 1 || absDifference > 3) {
                        isValidSequence = false;
                    } else {
                        boolean currentTrend = difference > 0;
                        if (sequenceTrend == null) {
                            sequenceTrend = currentTrend;
                        } else {
                            if (sequenceTrend ^ currentTrend) {
                                isValidSequence = false;
                            }
                        }
                    }
                }

                lastNumber = currentNumber;
            }
            if (isValidSequence) result++;
        }

        System.out.println(result);
    }


}
