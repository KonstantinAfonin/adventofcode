package org.konstantinafonin.adventofcode.year2024.day22.first;

public class Secret {
    public static long nextSecret(long secret) {

        // Calculate the result of multiplying the secret number by 64.
        // Then, mix this result into the secret number.
        // Finally, prune the secret number.
        long result = secret * 64;
        secret = mix(result, secret);
        secret = prune(secret);

        // Calculate the result of dividing the secret number by 32.
        // Round the result down to the nearest integer.
        // Then, mix this result into the secret number.
        // Finally, prune the secret number.
        result = Math.round(Math.floor((double)secret / 32.0D));
        secret = mix(result, secret);
        secret = prune(secret);

        // Calculate the result of multiplying the secret number by 2048.
        // Then, mix this result into the secret number.
        // Finally, prune the secret number.
        result = secret * 2048;
        secret = mix(result, secret);
        secret = prune(secret);

        return secret;
    }

    private static long mix(long secret, long ingredient) {
        return secret ^ ingredient;
    }

    private static long prune(long secret) {
        return secret % 16777216L;
    }

    public static void main(String[] args) {
        System.out.println(mix(42, 15));
        System.out.println(prune(100000000));
        System.out.println("nextSecret(123) = " + nextSecret(123));
    }
}
