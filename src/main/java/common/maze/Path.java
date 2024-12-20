package common.maze;

import common.Coordinate;

import java.util.HashSet;
import java.util.Set;

public abstract class Path {
    private static final long STEP_COST = 1;
    private static final long QUARTER_ROTATION_COST = 1_000;

    public final Set<Coordinate> previousCoordinates;
    protected long quarterRotations;
    public final Coordinate currentCoordinate;
    public final Coordinate currentVector;

    public Path(Coordinate currentCoordinate, Coordinate startVector) {
        previousCoordinates = new HashSet<>();

        this.currentCoordinate = currentCoordinate;
        this.currentVector = startVector;

        quarterRotations = 0;
    }

    public Path step(Coordinate vector) {

        if (Math.abs(vector.x) > 1 || Math.abs(vector.y) > 1) {
            throw new RuntimeException("invalid step vector " + vector);
        }

        long quarterRotations = Math.max(Math.abs(currentVector.x - vector.x), Math.abs(currentVector.y - vector.y));
        Coordinate newCoordinate = currentCoordinate.add(vector);

        Path newPath = newPath(newCoordinate, vector);

        newPath.previousCoordinates.addAll(previousCoordinates);
        newPath.previousCoordinates.add(currentCoordinate);

        newPath.quarterRotations += this.quarterRotations + quarterRotations;
        return newPath;
    }

    public boolean isValid(Maze maze) {
        boolean withinMatrix = currentCoordinate.isWithinMatix(maze.matrix);
        boolean stepsOnWall = Coordinate.get(maze.matrix, currentCoordinate) == MazeUtils.WALL;

        return withinMatrix && !stepsOnWall;
    }

    public abstract long value();
    public abstract Path newPath(Coordinate newCoordinate, Coordinate vector);
}