package org.konstantinafonin.adventofcode.year2024.day20;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.maze.MazeUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class First {

    private static final List<Coordinate> CHEAT_JUMPS = Arrays.asList(
            Coordinate.STEP_NORTH.add(Coordinate.STEP_NORTH),
            Coordinate.STEP_NORTH.add(Coordinate.STEP_EAST),
            Coordinate.STEP_NORTH.add(Coordinate.STEP_WEST),

            Coordinate.STEP_EAST.add(Coordinate.STEP_EAST),
            Coordinate.STEP_EAST.add(Coordinate.STEP_SOUTH),

            Coordinate.STEP_SOUTH.add(Coordinate.STEP_SOUTH),
            Coordinate.STEP_SOUTH.add(Coordinate.STEP_WEST),

            Coordinate.STEP_WEST.add(Coordinate.STEP_WEST)
    );

    public static void main(String[] args) {
        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day20/input_first.txt");
        Output.print(matrix);

        Coordinate startCoordinate = MazeUtils.findStart(matrix);
        Coordinate endCoordinate = MazeUtils.findEnd(matrix);

        Map<Coordinate, Long> shortestDistances = MazeUtils.calculateShortestDistances(matrix, startCoordinate, endCoordinate);

        TreeMap<Long, Long> cutsStatistics = new TreeMap<>();

        for (Map.Entry<Coordinate, Long> shortestDistanceEntry : shortestDistances.entrySet()) {
            Coordinate jumpStart = shortestDistanceEntry.getKey();
            Long distanceAtJump = shortestDistanceEntry.getValue();

            for (Coordinate cheatJump : CHEAT_JUMPS) {
                Coordinate landingCoordinate = jumpStart.add(cheatJump);

                Long distanceAtLandingCoordinate = shortestDistances.get(landingCoordinate);

                if (distanceAtLandingCoordinate != null) {
                    long distanceCut = distanceAtLandingCoordinate - distanceAtJump - 2;
                    if (distanceCut > 0) {
                        cutsStatistics.putIfAbsent(distanceCut, 0L);
                        cutsStatistics.put(distanceCut, cutsStatistics.get(distanceCut) + 1);
                    }
                }
            }
        }

        System.out.println(cutsStatistics);

        long result = 0;

        for (Map.Entry<Long, Long> entry : cutsStatistics.entrySet()) {
            if (entry.getKey() >= 100) {
                result += entry.getValue();
            }
        }

        System.out.println("result = " + result);

    }
}
