package common;

public class SimpleMath {

    public static int signum(int number) {
        return Integer.compare(number, 0);
    }

    public static long leastCommonMultiple(long first, long second) {
        first = Math.abs(first);
        second = Math.abs(second);
        if (first == 0 || second == 0) {
            throw new RuntimeException(String.format("can't find LCM for %s %s", first, second));
        }

        long biggerMultiplied;
        long smallerMultiplied;

        if (first % second == 0) {
            return first;
        } else if (second % first == 0) {
            return second;
        } else {

            long bigger = Math.max(first, second);
            long smaller = Math.min(first, second);

            biggerMultiplied = bigger;
            smallerMultiplied = smaller;

            while (biggerMultiplied % smallerMultiplied != 0) {
                smallerMultiplied += smaller;
                if (smallerMultiplied > biggerMultiplied) {
                    biggerMultiplied += bigger;
                }
            }
        }

        return biggerMultiplied;
    }

    public static void main(String[] args) {
        System.out.println(leastCommonMultiple(1, 7));
    }

}
