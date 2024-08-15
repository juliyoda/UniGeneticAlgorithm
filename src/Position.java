public class Position {
    private final int x;
    private final int y;


    public int getX() {
        return x;
    }

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public boolean isAdjacent(Position pos) {
        if (Math.abs(this.x - pos.x) == 1 && this.y == pos.y) {
            return true;
        } else if (Math.abs(this.y - pos.y) == 1 && this.x == pos.x) {
            return true;
        } else {
            return false;
        }
    }
}
