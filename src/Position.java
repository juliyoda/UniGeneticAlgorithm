public record Position(int x, int y) {

    public boolean isAdjacent(Position pos) {
        if (Math.abs(this.x - pos.x) == 1 && this.y == pos.y) {
            return true;
        } else if (Math.abs(this.y - pos.y) == 1 && this.x == pos.x) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Position{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
