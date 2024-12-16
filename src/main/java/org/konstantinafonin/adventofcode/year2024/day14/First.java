package org.konstantinafonin.adventofcode.year2024.day14;

import common.Coordinate;
import common.Resources;
import common.SimpleMath;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class First {

    private static final long SECONDS = 100;

    private static class Field {
        private static final long SPACE_WIDTH = 101;
        private static final long SPACE_HEIGHT = 103;

        private static final long QUADRANT_HEIGHT = SPACE_HEIGHT / 2;
        private static final long QUADRANT_WIDTH = SPACE_WIDTH / 2;

        public static final Coordinate NW_QUADRANT = new Coordinate(0, 0);
        public static final Coordinate SW_QUADRANT = new Coordinate(1, 0);
        public static final Coordinate NE_QUADRANT = new Coordinate(0, 1);
        public static final Coordinate SE_QUADRANT = new Coordinate(1, 1);

        public static Coordinate getQuadrant(Coordinate coordinate) {

            long adjustedY = coordinate.y + 1;
            long adjustedX = coordinate.x + 1;

            if (adjustedY == QUADRANT_HEIGHT + 1 || adjustedX == QUADRANT_WIDTH + 1) {
                return null;
            }

            long quadrantY = adjustedY <= QUADRANT_HEIGHT ? 0 : 1;
            long quadrantX = adjustedX <= QUADRANT_WIDTH ? 0 : 1;

            return new Coordinate(quadrantY, quadrantX);
        }
    }

    private static class Robot {
        private final Coordinate initialPosition;
        private final Coordinate velocity;

        public Robot(Coordinate initialPosition, Coordinate velocity) {
            this.initialPosition = initialPosition;
            this.velocity = velocity;
        }

        public Coordinate move(long seconds) {
            long newY = newCoordinate(seconds, initialPosition.y, velocity.y, Field.SPACE_HEIGHT);
            long newX = newCoordinate(seconds, initialPosition.x, velocity.x, Field.SPACE_WIDTH);

            return new Coordinate(newY, newX);
        }

        private long newCoordinate(long seconds, long initialPosition, long velocity, long dimensionLength) {
            long result = (initialPosition + velocity * seconds) % dimensionLength;
            if (result < 0) {
                result = dimensionLength + result;
            }

            return result;
        }

        @Override
        public String toString() {
            return "Robot{" +
                   "initialPosition=" + initialPosition +
                   ", velocity=" + velocity +
                   '}';
        }
    }

    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day14/input_first.txt"));

        List<Robot> robots = new ArrayList<>();

        Pattern robotPattern = Pattern.compile("p=(-?\\d+),(-?\\d+) v=(-?\\d+),(-?\\d+)");
        Matcher matcher = robotPattern.matcher(line);

        while (matcher.find()) {
            robots.add(
                    new Robot(
                            new Coordinate(toLong(matcher.group(2)), toLong(matcher.group(1))),
                            new Coordinate(toLong(matcher.group(4)), toLong(matcher.group(3)))
                    )
            );
        }

        System.out.println(robots);

        List<Coordinate> newCoordinates = new ArrayList<>();

        for (Robot robot : robots) {
            newCoordinates.add(robot.move(SECONDS));
        }

        Map<Coordinate, List<Coordinate>> quadrantsPopulations = new HashMap<>();

        quadrantsPopulations.put(Field.NW_QUADRANT, new ArrayList<>());
        quadrantsPopulations.put(Field.NE_QUADRANT, new ArrayList<>());
        quadrantsPopulations.put(Field.SW_QUADRANT, new ArrayList<>());
        quadrantsPopulations.put(Field.SE_QUADRANT, new ArrayList<>());

        for (Coordinate newCoordinate : newCoordinates) {
            System.out.println("newCoordinate = " + newCoordinate);
            Coordinate quadrant = Field.getQuadrant(newCoordinate);
            System.out.println("quadrant = " + quadrant);
            if (quadrant != null) {
                List<Coordinate> quadrantPopulation = quadrantsPopulations.get(quadrant);
                System.out.println("quadrantPopulation = " + quadrantPopulation);
                quadrantPopulation.add(newCoordinate);
            }
        }

        long result = 1;

        for (Map.Entry<Coordinate, List<Coordinate>> quadrant : quadrantsPopulations.entrySet()) {
            System.out.println("quadrant.getValue().size() = " + quadrant.getValue().size());
            result *= quadrant.getValue().size();
        }

        System.out.println(quadrantsPopulations);

        System.out.println(result);
    }

    private static long toLong(String longString) {
        return Long.parseLong(longString);
    }
}
