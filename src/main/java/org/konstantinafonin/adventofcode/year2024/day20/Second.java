package org.konstantinafonin.adventofcode.year2024.day20;

import common.Coordinate;
import common.Output;
import common.Resources;
import common.maze.MazeUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Second {

    private static final Set<Coordinate> SEED_CHEAT_JUMPS = new HashSet<>(Arrays.asList(
            Coordinate.STEP_NORTH.add(Coordinate.STEP_NORTH),
            Coordinate.STEP_NORTH.add(Coordinate.STEP_EAST),
            Coordinate.STEP_NORTH.add(Coordinate.STEP_WEST),

            Coordinate.STEP_EAST.add(Coordinate.STEP_EAST),
            Coordinate.STEP_EAST.add(Coordinate.STEP_SOUTH),

            Coordinate.STEP_SOUTH.add(Coordinate.STEP_SOUTH),
            Coordinate.STEP_SOUTH.add(Coordinate.STEP_WEST),

            Coordinate.STEP_WEST.add(Coordinate.STEP_WEST))
    );

    private static final long SEED_RADIUS = 2;

    private static final int MAXIMUM_CHEAT_JUMP_RADIUS = 20;
    private static final int TARGET_PICOSECONDS_CUT = 100;

    private record CheatJump(Coordinate jumpVector, long picosecondsElapsed) {
    }

    private static Set<CheatJump> growCheatJumps(long maxRadius) {

        List<Coordinate> includedCoordinates = new ArrayList<>();
        includedCoordinates.add(Coordinate.STEP_NORTH);
        includedCoordinates.add(Coordinate.STEP_EAST);
        includedCoordinates.add(Coordinate.STEP_SOUTH);
        includedCoordinates.add(Coordinate.STEP_WEST);

        Set<CheatJump> result = new HashSet<>();

        Set<Coordinate> currentSurface = SEED_CHEAT_JUMPS;
        long currentRadius = SEED_RADIUS;

        while (currentRadius <= maxRadius) {

            Set<Coordinate> newSurface = new HashSet<>();

            for (Coordinate currentSurfaceCoordinate : currentSurface) {

                if (!includedCoordinates.contains(currentSurfaceCoordinate)) {
                    result.add(new CheatJump(currentSurfaceCoordinate, currentRadius));
                    includedCoordinates.add(currentSurfaceCoordinate);
                }

                if (currentRadius != maxRadius) {
                    for (Coordinate vector : Coordinate.VECTORS) {

                        Coordinate newCoordinate = currentSurfaceCoordinate.add(vector);

                        if (!includedCoordinates.contains(newCoordinate)) {
                            newSurface.add(newCoordinate);
                        }
                    }

                }
            }

            currentSurface = newSurface;

            currentRadius++;
        }

        return result;
    }

//    private static Set<CheatJump> cheatJumps() {
//        Set<CheatJump> result = new HashSet<>();
//
//        collectCheatJumpsFrom(Coordinate.STEP_NORTH, Coordinate.ZERO, 1, result);
//        collectCheatJumpsFrom(Coordinate.STEP_EAST, Coordinate.ZERO, 1, result);
//        collectCheatJumpsFrom(Coordinate.STEP_SOUTH, Coordinate.ZERO, 1, result);
//        collectCheatJumpsFrom(Coordinate.STEP_WEST, Coordinate.ZERO, 1, result);
//
//        return result;
//    }
//
//    private static void collectCheatJumpsFrom(Coordinate currentCoordinate, Coordinate growingFrom, int currentDistance, Set<CheatJump> collector) {
//
//        collector.add(new CheatJump(currentCoordinate, currentDistance));
//
//        if (currentDistance < MAXIMUM_CHEAT_JUMP_RADIUS) {
//            for (Coordinate vector : Coordinate.VECTORS) {
//                Coordinate stepTo = currentCoordinate.add(vector);
//                if (!stepTo.equals(growingFrom) && !collector.contains(new CheatJump(stepTo, currentDistance + 1))) {
//                    collectCheatJumpsFrom(stepTo, currentCoordinate, currentDistance + 1, collector);
//                }
//            }
//        }
//    }

    public static void main(String[] args) {

        Set<CheatJump> cheatJumps = growCheatJumps(MAXIMUM_CHEAT_JUMP_RADIUS);

        System.out.println("cheat jumps size " + cheatJumps.size());
        System.out.println(cheatJumps);

        char[][] matrix = Resources.readCharMatrix("adventofcode/year2024/day20/input_second.txt");
        Output.print(matrix);

        Coordinate startCoordinate = MazeUtils.findStart(matrix);
        Coordinate endCoordinate = MazeUtils.findEnd(matrix);

        Map<Coordinate, Long> shortestDistances = MazeUtils.calculateShortestDistances(matrix, startCoordinate, endCoordinate);

        TreeMap<Long, Long> cutsStatistics = new TreeMap<>();

        for (Map.Entry<Coordinate, Long> shortestDistanceEntry : shortestDistances.entrySet()) {
            Coordinate jumpStart = shortestDistanceEntry.getKey();
            Long distanceAtJump = shortestDistanceEntry.getValue();

            for (CheatJump cheatJump : cheatJumps) {
                Coordinate landingCoordinate = jumpStart.add(cheatJump.jumpVector);

                Long distanceAtLandingCoordinate = shortestDistances.get(landingCoordinate);

                if (distanceAtLandingCoordinate != null) {
                    long distanceCut = distanceAtLandingCoordinate - distanceAtJump - cheatJump.picosecondsElapsed;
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
            if (entry.getKey() >= TARGET_PICOSECONDS_CUT) {
                result += entry.getValue();
            }
        }

        System.out.println("result = " + result);

    }
}
