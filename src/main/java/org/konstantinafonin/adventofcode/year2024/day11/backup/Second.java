package org.konstantinafonin.adventofcode.year2024.day11.backup;

import common.Resources;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Second {

    private static class Pile {
        private final HashMap<BigInteger, Stones> pile;

        public Pile() {
            this.pile = new HashMap<>();
        }

        public Stones getCurrentStones(BigInteger stoneId) {
            pile.computeIfAbsent(stoneId, (key) -> new Stones(key, BigInteger.ZERO));
            return pile.get(stoneId);
        }

        public void unpile(Stones stones) {
            System.out.println("unpiling " + stones);
            Stones currentStones = pile.get(stones.stoneId);
            currentStones.unpile(stones.numberOfStones);
            if (currentStones.numberOfStones.equals(BigInteger.ZERO)) {
                pile.remove(stones.stoneId);
            }
        }

        public void pileUp(List<Stones> stonesSet) {
            System.out.println("piling up " + stonesSet);
            for (Stones newStones : stonesSet) {
                Stones existingStones = getCurrentStones(newStones.stoneId);
                existingStones.pileUp(newStones.numberOfStones);
            }
        }

        public Collection<Stones> cloneAllCurrentStones() {
            Collection<Stones> values = pile.values();

            Set<Stones> result = new HashSet<>();

            for (Stones stones : values) {
                result.add(new Stones(stones.stoneId, stones.numberOfStones));
            }

            return result;
        }
    }

    private static class Stones {

        private static final BigInteger TWO_THOUSAND_TWENTY_FOUR = BigInteger.valueOf(2024);

        private final BigInteger stoneId;
        private BigInteger numberOfStones;

        public Stones(BigInteger stoneId, BigInteger numberOfStones) {
            this.stoneId = stoneId;
            this.numberOfStones = numberOfStones;
        }

        public void pileUp(BigInteger newStones) {
            numberOfStones = numberOfStones.add(newStones);
        }

        public void unpile(BigInteger amount) {
            numberOfStones = numberOfStones.subtract(amount);
        }

        public List<Stones> mutate() {
            BigInteger leftDescendant;
            BigInteger rightDescendant = null;

            if (stoneId.equals(BigInteger.ZERO)) {
                leftDescendant = BigInteger.ONE;
            } else if (stoneId.toString().length() % 2 == 0) {
                String numberString = stoneId.toString();
                int halfLength = numberString.length() / 2;
                leftDescendant = bigInteger(numberString.substring(0, halfLength));
                rightDescendant = bigInteger(numberString.substring(halfLength));
            } else {
                leftDescendant = stoneId.multiply(TWO_THOUSAND_TWENTY_FOUR);
            }

            List<Stones> result = new ArrayList<>();

            {
                result.add(new Stones(leftDescendant, numberOfStones));
            }

            if (rightDescendant != null) {
                result.add(new Stones(rightDescendant, numberOfStones));
            }

            System.out.printf("%s mutated to %s\n", this, result);

            return result;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Stones stones)) return false;
            return Objects.equals(stoneId, stones.stoneId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(stoneId);
        }

        @Override
        public String toString() {
            return String.format("%s x %s", stoneId.toString(), numberOfStones);
        }
    }

    private static BigInteger bigInteger(String numberString) {
        return new BigInteger(numberString, 10);
    }

    public static void main(String[] args) {

        int numberOfIterations = 25;

        String line = Resources.readLines("adventofcode/year2024/day11/input_second.txt")[0];

        String[] numbers = line.trim().split(" ");

        Pile pile = new Pile();

        for (String number : numbers) {
            pile.pileUp(Collections.singletonList(new Stones(bigInteger(number), BigInteger.ONE)));
        }

        System.out.println("Initial pile: " + pile.cloneAllCurrentStones());

        for (int i = 1; i <= numberOfIterations; i++) {
            Collection<Stones> thisGenerationStones = new HashSet<>(pile.cloneAllCurrentStones());
            for (Stones stones : thisGenerationStones) {
                List<Stones> mutationResult = stones.mutate();
                pile.unpile(stones);
                pile.pileUp(mutationResult);
            }
            System.out.printf("pile after the %s mutation is of %s size: %s\n", i, getNumberOfStones(pile), pile.cloneAllCurrentStones());
            //System.out.printf("number of stones is: %s\n", getNumberOfStones(i, initialStones));
        }

        BigInteger result = getNumberOfStones(pile);

        System.out.println(result);
    }

    private static BigInteger getNumberOfStones(Pile pile) {
        BigInteger result = BigInteger.ZERO;

        for (Stones stones : pile.cloneAllCurrentStones()) {
            result = result.add(stones.numberOfStones);
        }
        return result;
    }
}
