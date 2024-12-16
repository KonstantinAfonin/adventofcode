package org.konstantinafonin.adventofcode.year2024.day11;

import common.Resources;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Second {

    private static class Generation {

        private static final BigInteger TWO_THOUSAND_TWENTY_FOUR = BigInteger.valueOf(2024);

        private final int generationId;
        private final Map<BigInteger, BigInteger> pile;

        public Generation(List<BigInteger> initialStones) {
            this.pile = new HashMap<>();
            this.generationId = 0;

            for (BigInteger stoneId : initialStones) {
                pile.put(stoneId, BigInteger.ONE);
            }
        }

        private Generation(Map<BigInteger, BigInteger> pile, int generationId) {
            this.pile = pile;
            this.generationId = generationId;
        }

        public Generation nextGeneration() {

            Map<BigInteger, BigInteger> nextGenerationPile = new HashMap<>();

            for (Map.Entry<BigInteger, BigInteger> previousGenerationStones : pile.entrySet()) {

                List<BigInteger> mutatedStoneSet = mutateStone(previousGenerationStones.getKey());

                for (BigInteger mutatedStone : mutatedStoneSet) {
                    BigInteger newlyGenerated = previousGenerationStones.getValue();

                    BigInteger existingStones = BigInteger.ZERO;

                    if (nextGenerationPile.containsKey(mutatedStone)) {
                        existingStones = nextGenerationPile.get(mutatedStone);
                    }

                    BigInteger stonesToAdd = newlyGenerated.add(existingStones);

                    System.out.printf("adding %s (new %s existing %s) of %s\n", stonesToAdd, newlyGenerated, existingStones, mutatedStone);
                    nextGenerationPile.put(mutatedStone, stonesToAdd);
                }
            }

            return new Generation(nextGenerationPile, generationId + 1);
        }

        private BigInteger getNumberOfStones() {
            BigInteger result = BigInteger.ZERO;

            for (Map.Entry<BigInteger, BigInteger> stones : pile.entrySet()) {
                result = result.add(stones.getValue());
            }
            return result;
        }


        private List<BigInteger> mutateStone(BigInteger stoneId) {

            List<BigInteger> result = new ArrayList<>();

            if (stoneId.equals(BigInteger.ZERO)) {
                result.add(BigInteger.ONE);
            } else if (stoneId.toString().length() % 2 == 0) {
                String numberString = stoneId.toString();
                int halfLength = numberString.length() / 2;

                result.add(bigInteger(numberString.substring(0, halfLength)));
                result.add(bigInteger(numberString.substring(halfLength)));

            } else {
                result.add(stoneId.multiply(TWO_THOUSAND_TWENTY_FOUR));
            }

            System.out.printf("%s mutated to %s\n", stoneId, result);

            return result;
        }

        @Override
        public String toString() {
            return "Generation{" +
                   "generationId=" + generationId +
                   ", pile=" + pile +
                   '}';
        }
    }

    private static BigInteger bigInteger(String numberString) {
        return new BigInteger(numberString, 10);
    }

    public static void main(String[] args) {

        int numberOfIterations = 75;

        String line = Resources.readLines("adventofcode/year2024/day11/input_second.txt")[0];

        String[] numbers = line.trim().split(" ");

        List<BigInteger> initialStones = new ArrayList<>();

        for (String number : numbers) {
            initialStones.add(bigInteger(number));
        }

        Generation generation = new Generation(initialStones);

        System.out.println("Initial generation: " + generation);

        for (int i = 1; i <= numberOfIterations; i++) {
            generation = generation.nextGeneration();

            System.out.printf("next generation has %s stones: %s\n", generation.getNumberOfStones(), generation);
        }
    }
}
