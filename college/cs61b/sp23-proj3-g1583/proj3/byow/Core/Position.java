package byow.Core;

import java.util.ArrayList;
import java.util.List;

public class Position {
    private int x, y;
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }

    public static int compareX(Position a, Position b) {
        return a.getX() - b.getX();
    }
    public static int compareY(Position a, Position b) {
        return a.getY() - b.getY();
    }

    public List<Position> neighbors() {
        List<Position> neighbors = new ArrayList<>();
        neighbors.add(new Position(x - 1, y)); // left
        neighbors.add(new Position(x + 1, y)); // right
        neighbors.add(new Position(x, y - 1)); // down
        neighbors.add(new Position(x, y + 1)); // up
        return neighbors;
    }
}