package common;

import java.util.Objects;

public class Coordinate {

    public static final Coordinate ZERO = new Coordinate(0, 0);

    public static final Coordinate STEP_NORTH = new Coordinate(-1, 0);
    public static final Coordinate STEP_SOUTH = new Coordinate(1, 0);
    public static final Coordinate STEP_EAST = new Coordinate(0, 1);
    public static final Coordinate STEP_WEST = new Coordinate(0, -1);

    public static final Coordinate[] VECTORS = {Coordinate.STEP_NORTH, Coordinate.STEP_EAST, Coordinate.STEP_SOUTH, Coordinate.STEP_WEST};

    /* *********** FIELDS ************ */
    public final long y;
    public final long x;

    /* ******** CONSTRUCTORS ********* */
    public Coordinate(int y, int x) {
        this.y = y;
        this.x = x;
    }


    public Coordinate(long y, long x) {
        this.y = y;
        this.x = x;
    }

    /* ************* API ************* */
    public static char get(char[][] matrix, Coordinate coordinate) {
        return matrix[coordinate.getYInt()][coordinate.getXInt()];
    }

    public static void set(char[][] matrix, Coordinate coordinate, char value) {
        matrix[coordinate.getYInt()][coordinate.getXInt()] = value;
    }

    public Coordinate add(Coordinate coordinate) {
        return new Coordinate(this.y + coordinate.y, this.x + coordinate.x);
    }
    public Coordinate subtract(Coordinate coordinate) {
        return new Coordinate(this.y - coordinate.y, this.x - coordinate.x);
    }

    public int distance(Coordinate coordinate) {
        Coordinate difference = this.subtract(coordinate);
        return Math.abs(difference.getYInt()) + Math.abs(difference.getXInt());
    }

    public Coordinate negate() {
        return new Coordinate(-y, -x);
    }

    public boolean isWithinMatix(char[][] matrix) {
        return y >= 0 && x >= 0 && y < matrix.length && x < matrix[0].length;
    }


    public int getYInt() {
        return (int)y;
    }

    public int getXInt() {
        return (int)x;
    }

    /* ********** INHERITED ********** */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinate coordinate)) return false;
        return Objects.equals(y, coordinate.y) && Objects.equals(x, coordinate.x);
    }

    @Override
    public int hashCode() {
        return Objects.hash(y, x);
    }

    @Override
    public String toString() {
        return "[" + x + ", " + y + "]";
    }
}
