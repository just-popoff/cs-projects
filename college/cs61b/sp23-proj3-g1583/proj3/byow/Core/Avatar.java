package byow.Core;

import byow.TileEngine.TETile;

public class Avatar {
    private Position p;
    private TETile tile;
    public Avatar(Position a, TETile t) {
        this.p = a;
        this.tile = t;
    }

    public TETile getTile() {
        return this.tile;
    }

    public int accessX() {
        return this.p.getX();
    }
    public int accessY() {
        return this.p.getY();
    }

    public void modifyX(int x) {
        this.p = new Position(x, accessY());
    }
    public void modifyY(int y) {
        this.p = new Position(accessX(), y);
    }

}


