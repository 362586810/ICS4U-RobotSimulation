import javax.swing.*;

public class SimulationPanel {
    public static void main(String[] args) {
        JFrame frame = new JFrame("PNG Icon on JPanel");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        ImageIcon icon = new ImageIcon("/home/ewan/Downloads/ICS4U-RobotSimulation/robot.png"); 


        JLabel label = new JLabel(icon);
        label.setBounds(RobotGUI.Xposition, RobotGUI.Yposition, icon.getIconWidth(), icon.getIconHeight());
        panel.add(label);

        frame.add(panel);
        frame.setVisible(true);
    }
}
