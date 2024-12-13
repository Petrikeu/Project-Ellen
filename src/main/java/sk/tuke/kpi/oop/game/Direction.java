package sk.tuke.kpi.oop.game;

public enum Direction {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0),
    NORTHEAST(1, 1),
    NORTHWEST(-1, 1),
    SOUTHWEST(-1, -1),
    SOUTHEAST(1, -1),
    NONE(0, 0);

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
                return 270f;
            case NORTH:
                return 0f;
            case WEST:
                return 90f;
            case SOUTH:
                return 180f;
            case NORTHEAST:
                return 315f;
            case NORTHWEST:
                return 45f;
            case SOUTHWEST:
                return 135f;
            case SOUTHEAST:
                return 225f;
            default:
                return -1;
        }
    }
    public Direction combine(Direction other){
        if(this==other) return this;
        int combinedDx;
        int combinedDy;

        if(this.dx==other.dx){
            combinedDx = other.dx;
        }else{
            combinedDx = this.dx+ other.dx;
        }
        if(this.dy==other.dy){
            combinedDy = other.dy;
        } else{
            combinedDy = this.dy+other.dy;
        }

        for(Direction direction : Direction.values()){
            if((direction.dx==combinedDx) && (direction.dy==combinedDy)){
                return direction;
            }
        }
        return NONE;
    }
    public static Direction fromAngle(float angle){
        final float normalAngle = (angle % 360 + 360) % 360;
        /*angle = angle % 360;
        if(angle < 0) angle += 360;*/
        class Result {
            float minDiff = Float.MAX_VALUE;
            Direction closest = Direction.NONE;
        }
        Result result = new Result();
        for(Direction otherDirection : Direction.values()){
            final float directionAngle = otherDirection.getAngle();
            if(directionAngle<0) continue;
            final float difference = Math.abs(directionAngle-normalAngle);
            final float currDiff = Math.min(difference, 360-difference);
            if(currDiff<result.minDiff){
                result.minDiff = currDiff;
                result.closest = otherDirection;
            }
        }
        return result.closest;
    }
}

