package org.konstantinafonin.adventofcode.year2024.day14;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.SimpleMath;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Second {

    private static class Field {
        private static final int SPACE_WIDTH = 101;
        private static final int SPACE_HEIGHT = 103;

        private final List<Robot> robots;

        public Field(List<Robot> robots) {
            this.robots = robots;
        }

        public List<Coordinate> robotCoordinates() {

            List<Coordinate> result = new ArrayList<>();

            for (Robot robot : robots) {
                result.add(robot.currentPosition);
            }

            return result;
        }

        public void move(int seconds) {
            for (Robot robot : robots) {
                robot.move(seconds);
            }
        }

        public static char[][] toCharMatrix(List<Coordinate> robots) {
            Set<Coordinate> uniqueCoordinates = new HashSet<>(robots);

            char[][] result = new char[SPACE_HEIGHT][SPACE_WIDTH];

            for (int y = 0; y < SPACE_HEIGHT; y++) {
                for (int x = 0; x < SPACE_WIDTH; x++) {
                    if (uniqueCoordinates.contains(new Coordinate(y, x))) {
                        result[y][x] = '#';
                    } else {
                        result[y][x] = '.';
                    }
                }
            }

            return result;
        }
    }

    private static class Robot {
        private final Coordinate initialPosition;
        private final Coordinate velocity;
        private Coordinate currentPosition;

        public Robot(Coordinate initialPosition, Coordinate velocity) {
            this.initialPosition = initialPosition;
            this.velocity = velocity;
            this.currentPosition = initialPosition;
        }

        public Coordinate move(long seconds) {

            long newY = newCoordinate(seconds, initialPosition.y, velocity.y, Field.SPACE_HEIGHT);
            long newX = newCoordinate(seconds, initialPosition.x, velocity.x, Field.SPACE_WIDTH);

            currentPosition = new Coordinate(newY, newX);
            return currentPosition;
        }

        public long secondsToTheSamePosition() {
            long lcmX = SimpleMath.leastCommonMultiple(Field.SPACE_WIDTH, Math.abs(velocity.x));
            long secondsToX = lcmX / velocity.x;
            long lcmY = SimpleMath.leastCommonMultiple(Field.SPACE_HEIGHT, Math.abs(velocity.y));
            long secondsToY = lcmY / velocity.y;

            return SimpleMath.leastCommonMultiple(secondsToX, secondsToY);
        }


        private long newCoordinate(long seconds, long initialPosition, long velocity, long dimensionLength) {
            long result = (initialPosition + velocity * seconds) % dimensionLength;
            if (result < 0) {
                result = dimensionLength + result;
            }

            return result;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Robot robot)) return false;
            return Objects.equals(initialPosition, robot.initialPosition) && Objects.equals(velocity, robot.velocity) && Objects.equals(currentPosition, robot.currentPosition);
        }

        @Override
        public int hashCode() {
            return Objects.hash(initialPosition, velocity, currentPosition);
        }

        @Override
        public String toString() {
            return "Robot{" +
                   "initialPosition=" + initialPosition +
                   ", velocity=" + velocity +
                   ", currentPosition=" + currentPosition +
                   '}';
        }
    }

    private static long emptyLines(List<Coordinate> coordinates) {
        HashSet<Long> filledLines = new HashSet<>();

        for (Coordinate coordinate : coordinates) {
            filledLines.add(coordinate.y);
        }

        return Field.SPACE_HEIGHT - filledLines.size();
    }

    private static long emptyColumns(List<Coordinate> coordinates) {
        HashSet<Long> filledColumns = new HashSet<>();

        for (Coordinate coordinate : coordinates) {
            filledColumns.add(coordinate.x);
        }

        return Field.SPACE_HEIGHT - filledColumns.size();
    }

    public static void main(String[] args) throws Exception {
        String line = new String(Resources.readBytes("adventofcode/year2024/day14/input_second.txt"));

        List<Robot> robots = new ArrayList<>();

        Pattern robotPattern = Pattern.compile("p=(-?\\d+),(-?\\d+) v=(-?\\d+),(-?\\d+)");
        Matcher matcher = robotPattern.matcher(line);

        while (matcher.find()) {
            Robot robot = new Robot(
                    new Coordinate(toLong(matcher.group(2)), toLong(matcher.group(1))),
                    new Coordinate(toLong(matcher.group(4)), toLong(matcher.group(3)))
            );
            robots.add(robot);

            long secondsToTheSamePosition = robot.secondsToTheSamePosition();

            System.out.println("robot = " + robot);
            System.out.println("robot.secondsToTheSamePosition() = " + secondsToTheSamePosition);
            System.out.println("robots.get(0).move(x) = " + robot.move(robot.secondsToTheSamePosition()));
        }

        Field field = new Field(robots);

        field.move(6644);
        System.out.println("moving to 6644");
        Output.print(Field.toCharMatrix(field.robotCoordinates()));

        FileOutputStream fileOutputStream = new FileOutputStream("output_day14_2.txt");
        for (int i = 0; i < 10403; i++) {
            field.move(i);
            fileOutputStream.write(("i = " + i + "\n").getBytes());
            Output.write(Field.toCharMatrix(field.robotCoordinates()), fileOutputStream);
        }
        fileOutputStream.close();
    }

    private static long toLong(String longString) {
        return Long.parseLong(longString);
    }

}
