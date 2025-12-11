package entity;

public enum Direction {
    LEFT, RIGHT, UP, DOWN;

    public boolean isOpposite(Direction other) {
        return (this == LEFT && other == RIGHT)
                || (this == RIGHT && other == LEFT)
                || (this == UP && other == DOWN)
                || (this == DOWN && other == UP);
    }
}
