package entity;

import java.util.Objects;

public class Position {
    public final int row;
    public final int col;

    public Position(int r, int c) {
        this.row = r;
        this.col = c;
    }

    public Position move(Direction d) {
        switch (d) {
            case LEFT:  return new Position(row, col - 1);
            case RIGHT: return new Position(row, col + 1);
            case UP:    return new Position(row - 1, col);
            case DOWN:  return new Position(row + 1, col);
        }
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Position)) return false;
        Position p = (Position) o;
        return row == p.row && col == p.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

}
