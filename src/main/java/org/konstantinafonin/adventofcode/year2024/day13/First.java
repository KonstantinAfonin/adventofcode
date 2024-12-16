package org.konstantinafonin.adventofcode.year2024.day13;

import common.Coordinate;
import common.Resources;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class First {

    private static class Machine {

        private final int A_COST = 3;
        private final int B_COST = 1;
        private final int MAX_CLICKS = 100;

        private final Coordinate buttonA;
        private final Coordinate buttonB;
        private final Coordinate prize;

        public Machine(Coordinate buttonA, Coordinate buttonB, Coordinate prize) {
            this.buttonA = buttonA;
            this.buttonB = buttonB;
            this.prize = prize;
        }

        public long solve() {
            double aClicks = ((double)prize.x * (double)buttonB.y - (double)prize.y * (double)buttonB.x) / ((double)buttonA.x * (double)buttonB.y - (double)buttonA.y * (double)buttonB.x);
            double bClicks = ((double)prize.x - (double)buttonA.x * aClicks) / (double)buttonB.x;

            if (isInteger(aClicks) && isInteger(bClicks)) {
                return cost(aClicks, bClicks);
            } else if (isInfinity(aClicks) || isInfinity(bClicks)) {
                return 0;
            } else if (isNan(aClicks) || isNan(bClicks)) {
                System.out.println("INFINITE CASE");
                return 0;
                // proportional cae
            }

            return 0;
        }

        private boolean isInteger(double value) {
            return value % 1 == 0;
        }

        private boolean isInfinity(double value) {
            return Double.isInfinite(value);
        }

        private boolean isNan(double value) {
            return Double.isNaN(value);
        }

        private long cost(double aClicks, double bClicks) {
            if (aClicks <= MAX_CLICKS && bClicks <= MAX_CLICKS) {
                return Math.round(aClicks) * A_COST + Math.round(bClicks) * B_COST;
            } else {
                return 0;
            }
        }

        @Override
        public String toString() {
            return "Machine{" +
                   "buttonA=" + buttonA +
                   ", buttonB=" + buttonB +
                   ", prize=" + prize +
                   '}';
        }
    }

    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day13/input_first.txt"));

        Pattern machinePattern = Pattern.compile("Button A: X\\+(\\d+), Y\\+(\\d+)\\s+Button B: X\\+(\\d+), Y\\+(\\d+)\\s+Prize: X=(\\d+), Y=(\\d+)");
        Matcher matcher = machinePattern.matcher(line);

        long result = 0;

        while (matcher.find()) {
            Coordinate buttonA = new Coordinate(toLong(matcher.group(2)), toLong(matcher.group(1)));
            Coordinate buttonB = new Coordinate(toLong(matcher.group(4)), toLong(matcher.group(3)));
            Coordinate prize = new Coordinate(toLong(matcher.group(6)), toLong(matcher.group(5)));
            Machine machine = new Machine(buttonA, buttonB, prize);

            result += machine.solve();
        }

        System.out.println(result);
    }

    private static long toLong(String longString) {
        return Long.parseLong(longString);
    }
}
