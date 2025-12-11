package entity;

import java.util.LinkedList;
import java.util.List;

public class Snake {
    private final LinkedList<Position> body = new LinkedList<>();

    public Snake() {
        body.add(new Position(10, 10));
        body.add(new Position(10, 9));
        body.add(new Position(10, 8));
    }

    public Position getHead() {
        return body.getFirst();
    }

    public List<Position> getBody() {
        return body;
    }

    public void grow(Position newHead) {
        body.addFirst(newHead);
    }

    public void move(Position newHead) {
        body.addFirst(newHead);
        body.removeLast();
    }

    public boolean hitsItself(Position newHead) {
        for (Position p : body)
            if (p.equals(newHead))
                return true;
        return false;
    }
}
