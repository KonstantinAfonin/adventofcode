package org.konstantinafonin.adventofcode.year2024.day11;

import common.Resources;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class First {

    private static class StoneLibrary {
        private final HashMap<BigInteger, Stone> library;

        public StoneLibrary() {
            this.library = new HashMap<>();
        }

        public Stone getStone(BigInteger number) {
            if (number == null) return null;

            library.computeIfAbsent(number, (key) -> new Stone(key, this));
            return library.get(number);
        }

        public Collection<Stone> getStones() {
            return library.values();
        }
    }

    private static class Stone {

        private static final BigInteger TWO_THOUSAND_TWENTY_FOUR = BigInteger.valueOf(2024);

        private final BigInteger number;
        private final StoneLibrary library;

        public Stone leftDescendant;
        public Stone rightDescendant;

        public Stone(BigInteger number, StoneLibrary library) {
            this.number = number;
            this.library = library;
        }

        public void mutate() {
            if (leftDescendant != null && rightDescendant != null) {
                return;
            }

            BigInteger leftDescendant;
            BigInteger rightDescendant = null;

            if (number.equals(BigInteger.ZERO)) {
                leftDescendant = BigInteger.ONE;
            } else if (number.toString().length() % 2 == 0) {
                String numberString = number.toString();
                int halfLength = numberString.length() / 2;
                leftDescendant = bigInteger(numberString.substring(0, halfLength));
                rightDescendant = bigInteger(numberString.substring(halfLength));
            } else {
                leftDescendant = number.multiply(TWO_THOUSAND_TWENTY_FOUR);
            }

            this.leftDescendant = library.getStone(leftDescendant);
            this.rightDescendant = library.getStone(rightDescendant);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Stone stone)) return false;
            return Objects.equals(number, stone.number);
        }

        @Override
        public int hashCode() {
            return Objects.hash(number);
        }

        @Override
        public String toString() {
            return number.toString();
        }
    }

    private static int getNumberOfStones(int afterIterations, Stone stone) {
        if (stone == null) return 0;
        if (afterIterations == 0) {
            return 1;
        } else {
            return getNumberOfStones(afterIterations - 1, stone.leftDescendant) + getNumberOfStones(afterIterations - 1, stone.rightDescendant);
        }
    }

    private static BigInteger bigInteger(String numberString) {
        return new BigInteger(numberString, 10);
    }

    public static void main(String[] args) {

        int numberOfIterations = 25;

        String line = Resources.readLines("adventofcode/year2024/day11/input_first.txt")[0];

        String[] numbers = line.trim().split(" ");

        StoneLibrary library = new StoneLibrary();
        List<Stone> initialStones = new ArrayList<>();

        for (String number : numbers) {
            initialStones.add(library.getStone(bigInteger(number)));
        }

        for (int i = 1; i <= numberOfIterations; i++) {
            System.out.println("this generation stones " + library.getStones());
            Collection<Stone> thisGenerationStones = new HashSet<>(library.getStones());
            for (Stone stone : thisGenerationStones) {
                stone.mutate();
            }
            System.out.printf("library after the %s mutation is of %s size: %s\n", i, library.getStones().size(), library.getStones());
            System.out.printf("number of stones is: %s\n", getNumberOfStones(i, initialStones));
        }

        long result = getNumberOfStones(numberOfIterations, initialStones);

        System.out.println(result);
    }

    private static long getNumberOfStones(int numberOfIterations, List<Stone> initialStones) {
        long result = 0;

        for (Stone stone : initialStones) {
            result += getNumberOfStones(numberOfIterations, stone);
        }
        return result;
    }
}
