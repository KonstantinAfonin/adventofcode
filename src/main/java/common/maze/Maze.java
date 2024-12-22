package common.maze;

import common.CharMatrix;
import common.Coordinate;
import common.Output;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static common.maze.MazeUtils.EMPTY;
import static common.maze.MazeUtils.END;
import static common.maze.MazeUtils.START;

public class Maze <T extends Path> {

    @FunctionalInterface
    public interface InitialPathProvider<T extends Path> {
        T getPath(Coordinate startCoordinate);
    }

    public static class DirectedValues {
        private final Map<Coordinate, Long> values;

        public DirectedValues() {
            values = new HashMap<>();
        }

        public Long getValue(Coordinate vector) {
            return values.get(vector);
        }

        public void setValue(Coordinate vector, Long value) {
            values.put(vector, value);
        }
    }

    public static final char STEP = '@';

    public final char[][] matrix;
    private final DirectedValues[][] leastKnownValues;
    private final Coordinate startCoordinate;
    private final Coordinate endCoordinate;

    public Maze(char[][] matrix) {
        this.matrix = matrix;

        startCoordinate = CharMatrix.findSymbol(matrix, START);
        endCoordinate = CharMatrix.findSymbol(matrix, END);

        leastKnownValues = new DirectedValues[matrix.length][matrix[0].length];

        for (int y = 0; y < leastKnownValues.length; y++) {
            for (int x = 0; x < leastKnownValues[0].length; x++) {
                leastKnownValues[y][x] = new DirectedValues();
            }
        }
    }


    List<T> cheapestPaths;
    long cheapestPathValue;

    public void output(T path) {
        for (Coordinate coordinate : path.previousCoordinates) {
            Coordinate.set(matrix, coordinate, STEP);
        }
        Output.print(matrix);
        for (Coordinate coordinate : path.previousCoordinates) {
            Coordinate.set(matrix, coordinate, EMPTY);
        }
    }


    public List<T> getCheapestPaths(InitialPathProvider<T> initialPathProvider) {
        cheapestPaths = new ArrayList<>();
        cheapestPathValue = Long.MAX_VALUE;
        collectCheapestPathsFrom(initialPathProvider.getPath(startCoordinate));
        return cheapestPaths;
    }

    private void collectCheapestPathsFrom(T previousPath) {

        for (Coordinate vector : Coordinate.VECTORS) {
            T currentPath = (T)previousPath.step(vector);

            long currentPathValue = currentPath.value();

            if (currentPath.currentCoordinate.equals(endCoordinate)) {
                //output(currentPath);
                if (currentPathValue == cheapestPathValue) {
                    cheapestPaths.add(currentPath);
                } else if (currentPathValue < cheapestPathValue) {
                    cheapestPaths.clear();
                    cheapestPaths.add(currentPath);

                    cheapestPathValue = currentPathValue;
                }
            } else if (currentPath.isValid(this) && currentPathValue < cheapestPathValue) {

                DirectedValues directedValues = leastKnownValues[currentPath.currentCoordinate.getYInt()][currentPath.currentCoordinate.getXInt()];

                Long leastKnownBackwards = directedValues.getValue(vector.negate());
                boolean goingBackwards = leastKnownBackwards != null && leastKnownBackwards <= currentPathValue;
                if (!goingBackwards) {
                    Long leastKnownValue = directedValues.getValue(vector);
                    boolean stepsOnBetterPath = leastKnownValue != null && leastKnownValue < currentPathValue;

                    if (!stepsOnBetterPath) {
                        directedValues.setValue(vector, currentPathValue);
                        collectCheapestPathsFrom(currentPath);
                    }
                }
            }
        }
    }
}
