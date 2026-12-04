public class Robot {

    private int xPosition;
    private int yPosition;
    private char direction;
    private int homeX;
    private int homeY;

    public Robot() {
        homeX = 0;
        homeY = 0;

        xPosition = homeX;
        yPosition = homeY;
        direction = 'N';
    }

    public void turnLeft() {
        switch (direction) {
            case 'N': direction = 'W'; break;
            case 'W': direction = 'S'; break;
            case 'S': direction = 'E'; break;
            case 'E': direction = 'N'; break;
        }
    }

    public void turnRight() {
        switch (direction) {
            case 'N': direction = 'E'; break;
            case 'E': direction = 'S'; break;
            case 'S': direction = 'W'; break;
            case 'W': direction = 'N'; break;
        }
    }

    public void moveForward() {
        switch (direction) {
            case 'N': yPosition++; break;
            case 'S': yPosition--; break;
            case 'E': xPosition++; break;
            case 'W': xPosition--; break;
        }
    }

    public void moveBack() {
        switch (direction) {
            case 'N': yPosition--; break;
            case 'S': yPosition++; break;
            case 'E': xPosition--; break;
            case 'W': xPosition++; break;
        }
    }

    public void reset() {
        xPosition = homeX;
        yPosition = homeY;
        direction = 'N';
    }

    public int getXPosition() {
        return xPosition;
    }

    public int getYPosition() {
        return yPosition;
    }

    public char getDirection() {
        return direction;
    }

    public int getHomeX() {
        return homeX;
    }

    public int getHomeY() {
        return homeY;
    }

    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    public void setDirection(char direction) {
        if (direction == 'N' || direction == 'S'
                || direction == 'E' || direction == 'W') {
            this.direction = direction;
        }
    }

    public void setHomeX(int homeX) {
        this.homeX = homeX;
    }

    public void setHomeY(int homeY) {
        this.homeY = homeY;
    }
}
