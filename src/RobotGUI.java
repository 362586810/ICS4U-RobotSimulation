import javax.swing.*;
import java.awt.*;

public class RobotGUI extends JFrame {

    private Robot robot;
    private SimulationPanel simulationPanel;
    private JLabel xOutput;
    private JLabel yOutput;
    private JLabel directionOutput;

    public RobotGUI() {

        robot = new Robot();
        simulationPanel = new SimulationPanel(robot);

        setTitle("Robot Simulation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel outputPanel = new JPanel();

        xOutput = new JLabel();
        yOutput = new JLabel();
        directionOutput = new JLabel();

        outputPanel.add(xOutput);
        outputPanel.add(yOutput);
        outputPanel.add(directionOutput);

        add(outputPanel, BorderLayout.NORTH);
        add(simulationPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton leftButton = new JButton("Turn Left");
        JButton rightButton = new JButton("Turn Right");
        JButton forwardButton = new JButton("Move");
        JButton backButton = new JButton("Back");
        JButton resetButton = new JButton("Reset");

        buttonPanel.add(leftButton);
        buttonPanel.add(rightButton);
        buttonPanel.add(forwardButton);
        buttonPanel.add(backButton);
        buttonPanel.add(resetButton);

        add(buttonPanel, BorderLayout.SOUTH);

        leftButton.addActionListener(e -> {
            robot.turnLeft();
            updateDisplay();
        });

        rightButton.addActionListener(e -> {
            robot.turnRight();
            updateDisplay();
        });

        forwardButton.addActionListener(e -> moveRobot(true));
        backButton.addActionListener(e -> moveRobot(false));

        resetButton.addActionListener(e -> {
            robot.reset();
            updateDisplay();
        });

        updateDisplay();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void moveRobot(boolean forward) {

        int newX = robot.getXPosition();
        int newY = robot.getYPosition();

        char direction = robot.getDirection();

        if (forward) {
            switch (direction) {
                case 'N': newY++; break;
                case 'S': newY--; break;
                case 'E': newX++; break;
                case 'W': newX--; break;
            }
        } else {
            switch (direction) {
                case 'N': newY--; break;
                case 'S': newY++; break;
                case 'E': newX--; break;
                case 'W': newX++; break;
            }
        }

        if (newX >= simulationPanel.getLeftBoundary()
                && newX <= simulationPanel.getRightBoundary()
                && newY >= simulationPanel.getBottomBoundary()
                && newY <= simulationPanel.getTopBoundary()) {

            if (forward) {
                robot.moveForward();
            } else {
                robot.moveBack();
            }
        }

        updateDisplay();
    }

    private void updateDisplay() {

        xOutput.setText("X: " + robot.getXPosition());
        yOutput.setText("Y: " + robot.getYPosition());
        directionOutput.setText(
                "Direction: " + robot.getDirection()
        );

        simulationPanel.repaint();
    }
}
