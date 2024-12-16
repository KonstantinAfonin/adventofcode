package org.konstantinafonin.adventofcode.year2024.day7;

import common.Resources;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

public class Second {

    private static final List<BiFunction<BigInteger, BigInteger, BigInteger>> FUNCTIONS = List.of(
            BigInteger::add,
            BigInteger::multiply,
            (a, b) -> new BigInteger(a.toString() + b.toString())
    );

    private static final String[] FUNCTION_NAMES = {"sum", "mul", "concat"};

    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day7/input_first.txt");

        BigInteger result = BigInteger.ZERO;

        for (String line : lines) {

            String[] splitted = line.split(":");
            BigInteger targetValue = BigInteger.valueOf(Long.parseLong(splitted[0].trim()));

            List<BigInteger> members = Arrays.stream(splitted[1].trim().split(" ")).map(value -> BigInteger.valueOf(Long.parseLong(value))).collect(Collectors.toList());

            if (canCombine(targetValue, members, null)) {
                result = result.add(targetValue);
            } else {
                System.out.println("can't combine: " + line);
            }
        }

        System.out.println(result);
    }

    private static boolean canCombine(BigInteger targetValue, List<BigInteger> remainingMembers, BigInteger valueSoFar) {
        if (remainingMembers.size() == 0) {
            return valueSoFar.equals(targetValue);
        } else if (valueSoFar != null && valueSoFar.compareTo(targetValue) > 0) {
            return false;
        }

        BigInteger currentMember = remainingMembers.get(0);
        for (int i = 0; i < FUNCTIONS.size(); i++) {

            BiFunction<BigInteger, BigInteger, BigInteger> function = FUNCTIONS.get(i);

            BigInteger furtherValueSoFar;

            if (valueSoFar != null) {
                furtherValueSoFar = function.apply(valueSoFar, currentMember);
            } else {
                furtherValueSoFar = currentMember;
            }

            if (canCombine(targetValue, remainingMembers.subList(1, remainingMembers.size()), furtherValueSoFar)) {
                return true;
            }
        }

        return false;
    }
}
