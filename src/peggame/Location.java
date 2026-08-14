package peggame;

import java.util.Objects;

public class Location {
    private int row;
    private int column;

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Location(int row, int col) {
        this.row = row;
        this.column = col;
    }

    public String toString() {
        return "r" + row + "-c" + column;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (other instanceof Location) {
            Location location = (Location) other;
            return this.column == location.column && this.row == location.row;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
}
