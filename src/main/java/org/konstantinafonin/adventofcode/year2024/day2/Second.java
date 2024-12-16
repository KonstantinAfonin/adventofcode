package org.konstantinafonin.adventofcode.year2024.day2;

import common.Resources;

public class Second {
    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day2/input_second.txt");

        long result = 0;

        for (String line : lines) {
            String[] numberStrings = line.trim().split("\\s+");

            long[] numbers = new long[numberStrings.length];

            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = Long.parseLong(numberStrings[i].trim());
            }

            boolean isValidSequence = analyzeSequence(numbers);

            // problem dampener
            if (!isValidSequence) {

                Long lastSkipped = null;

                for (int i = 0; i < numbers.length && !isValidSequence; i++) {
                    if (i != 0) {
                        numbers[i - 1] = lastSkipped;
                    }

                    lastSkipped = numbers[i];
                    numbers[i] = -1;

                    isValidSequence = analyzeSequence(numbers);
                }
            }

            if (isValidSequence) result++;
        }

        System.out.println(result);
    }

    private static boolean analyzeSequence(long[] numbers) {
        Long lastNumber = null;

        Boolean sequenceTrend = null;
        boolean isValidSequence = true;

        for (int i = 0; i < numbers.length && isValidSequence; i++) {
            long currentNumber = numbers[i];

            if (currentNumber == -1) {
                continue;
            }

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
        return isValidSequence;
    }


}
