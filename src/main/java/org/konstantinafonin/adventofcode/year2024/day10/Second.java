package org.konstantinafonin.adventofcode.year2024.day10;

import common.Cloning;
import common.Coordinate;
import common.Resources;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Second {

    private static class TopographicMap {

        private static final char TRAIL_START_HEIGHT = '0';
        private static final char TRAIL_END_HEIGHT = '9';

        private static final Coordinate STEP_NORTH = new Coordinate(-1, 0);
        private static final Coordinate STEP_SOUTH = new Coordinate(1, 0);
        private static final Coordinate STEP_EAST = new Coordinate(0, 1);
        private static final Coordinate STEP_WEST = new Coordinate(0, -1);

        public final char[][] matrix;

        public TopographicMap(String resource) {
            this.matrix = Resources.readCharMatrix(resource);
        }

        public Set<Coordinate> getTrailends(Coordinate trailhead) {
            List<List<Coordinate>> trails = getTrails(trailhead);

            Set<Coordinate> result = new HashSet<>();

            for (List<Coordinate> trail : trails) {
                result.add(trail.get(trail.size() - 1));
            }

            return result;
        }

        public List<List<Coordinate>> getTrails(Coordinate trailhead) {
            return getTrails(Collections.emptyList(), trailhead);
        }

        private List<List<Coordinate>> getTrails(List<Coordinate> trailBeforeCurrent, Coordinate currentCoordinate) {

            List<Coordinate> trailWithCurrent = add(trailBeforeCurrent, currentCoordinate);

            if (matrix[currentCoordinate.getYInt()][currentCoordinate.getXInt()] == TRAIL_END_HEIGHT) {
                return Collections.singletonList(trailWithCurrent);
            }

            List<List<Coordinate>> result = new ArrayList<>();

            Coordinate oneToNorth = currentCoordinate.add(STEP_NORTH);
            if (isGoodStep(oneToNorth, currentCoordinate, trailWithCurrent)) {
                result.addAll(getTrails(trailWithCurrent, oneToNorth));
            }

            Coordinate oneToEast = currentCoordinate.add(STEP_EAST);
            if (isGoodStep(oneToEast, currentCoordinate, trailWithCurrent)) {
                result.addAll(getTrails(trailWithCurrent, oneToEast));
            }

            Coordinate oneToSouth = currentCoordinate.add(STEP_SOUTH);
            if (isGoodStep(oneToSouth, currentCoordinate, trailWithCurrent)) {
                result.addAll(getTrails(trailWithCurrent, oneToSouth));
            }

            Coordinate oneToWest = currentCoordinate.add(STEP_WEST);
            if (isGoodStep(oneToWest, currentCoordinate, trailWithCurrent)) {
                result.addAll(getTrails(trailWithCurrent, oneToWest));
            }

            return result;
        }

        private String trail(List<Coordinate> trail) {

            StringBuilder result = new StringBuilder();

            for (Coordinate coordinate : trail) {
                result.append(matrix[coordinate.getYInt()][coordinate.getXInt()]);
            }

            result.append(trail);

            return result.toString();
        }

        private boolean isGoodStep(Coordinate towards, Coordinate current, List<Coordinate> trailWithCurrent) {
            return towards.isWithinMatix(matrix) && !trailWithCurrent.contains(towards) && matrix[towards.getYInt()][towards.getXInt()] - matrix[current.getYInt()][current.getXInt()] == 1;
        }

        private List<Coordinate> add(List<Coordinate> trailSoFar, Coordinate currentCoordinate) {
            List<Coordinate> result = Cloning.clone(trailSoFar);
            result.add(currentCoordinate);
            return result;
        }

        public List<Coordinate> getTrailheads() {

            List<Coordinate> result = new ArrayList<>();

            for (int y = 0; y < matrix.length; y++) {
                for (int x = 0; x < matrix[0].length; x++) {
                    if (matrix[y][x] == TRAIL_START_HEIGHT) {
                        result.add(new Coordinate(y, x));
                    }
                }
            }

            return result;
        }
    }

    public static void main(String[] args) {

        TopographicMap topographicMap = new TopographicMap("adventofcode/year2024/day10/input_second.txt");

        List<Coordinate> trailheads = topographicMap.getTrailheads();

        long result = 0;

        for (Coordinate trailhead : trailheads) {
            List<List<Coordinate>> trails = topographicMap.getTrails(trailhead);
            System.out.println(trails);
            int trailsNumber = trails.size();
            System.out.println(trailsNumber);
            result += trailsNumber;
        }

        System.out.println(result);
    }

}
