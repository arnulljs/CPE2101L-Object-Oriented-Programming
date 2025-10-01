import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AppendPanelExample {

    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("Append Panel Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        // Create the parent panel with FlowLayout to stack panels vertically
        final JPanel parentPanel = new JPanel();
        parentPanel.setLayout(new FlowLayout(FlowLayout.CENTER)); // Set vertical flow layout
        parentPanel.setPreferredSize(new Dimension(400, 200)); // Set the preferred height to a small value
        parentPanel.setAlignmentX(Component.LEFT_ALIGNMENT); // Optional: Align to left

        // Add a vertical gap between components in the FlowLayout
        parentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 10)); // 10px vertical gap

        // Create the button that will append a new panel
        JButton appendButton = new JButton("Add New Panel");

        // Action listener to append a new panel when the button is clicked
        appendButton.addActionListener(new ActionListener() {
           
            public void actionPerformed(ActionEvent e) {
                // Create a new panel and set a random background color
                JPanel newPanel = new JPanel();
                newPanel.setBackground(getRandomColor());
                newPanel.add(new JLabel("New Panel"));

                // Set a fixed size for each new panel (small height)
                newPanel.setPreferredSize(new Dimension(380, 50)); // Width 380, Height 50

                // Append the new panel to the parent panel
                parentPanel.add(newPanel);

                // Revalidate and repaint the parent panel to update the layout
                parentPanel.revalidate();
                parentPanel.repaint();
            }
        });

        // Add the button and the parent panel to the frame
        frame.getContentPane().add(appendButton, BorderLayout.NORTH);
        frame.getContentPane().add(new JScrollPane(parentPanel), BorderLayout.CENTER);

        frame.setVisible(true);
    }

    // Helper method to generate a random color
    private static Color getRandomColor() {
        Random rand = new Random();
        return new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
    }
}
