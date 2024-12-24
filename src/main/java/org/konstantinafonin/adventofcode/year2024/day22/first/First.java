package org.konstantinafonin.adventofcode.year2024.day22.first;

import common.Resources;
import org.konstantinafonin.adventofcode.year2024.day22.Secret;

public class First {

    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day22/input_first.txt");

        long result = 0;

        for (String line : lines) {
            long secret = Long.parseLong(line);
            result += twoThousandsSecret(secret);
        }

        System.out.println("result = " + result);
    }

    public static long twoThousandsSecret(long secret) {
        for (int i = 0; i < 2000; i++) {
            secret = Secret.nextSecret(secret);
        }

        return secret;
    }
}
