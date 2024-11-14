package sk.tuke.kpi.oop.game;

public enum Direction {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;

    }
    public int getDx() {
        return dx;
    }
    public int getDy() {
        return dy;
    }
    public float getAngle(){
        switch(this) {
            case EAST:
                return 0f;
            case NORTH:
                return 90f;
            case WEST:
                return 180f;
            case SOUTH:
                return 270f;
            default:
                return -1;
        }
    }
}
