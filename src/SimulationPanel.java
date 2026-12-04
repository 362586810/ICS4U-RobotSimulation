import javax.swing.*;
import java.awt.*;

public class SimulationPanel extends JPanel {

    private int leftBoundary = -10;
    private int rightBoundary = 10;
    private int topBoundary = 10;
    private int bottomBoundary = -10;
    private Robot robot;

    public SimulationPanel(Robot robot) {
        this.robot = robot;

        setPreferredSize(new Dimension(400, 400));
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int scale = 18;

        int screenX = getWidth() / 2
                + robot.getXPosition() * scale;

        int screenY = getHeight() / 2
                - robot.getYPosition() * scale;

        g.fillOval(screenX - 5, screenY - 5, 10, 10);
        g.drawString(
                String.valueOf(robot.getDirection()),
                screenX + 8,
                screenY
        );
    }

    public int getLeftBoundary() {
        return leftBoundary;
    }

    public int getRightBoundary() {
        return rightBoundary;
    }

    public int getTopBoundary() {
        return topBoundary;
    }

    public int getBottomBoundary() {
        return bottomBoundary;
    }
}
