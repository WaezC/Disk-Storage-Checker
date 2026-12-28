import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.*;


public class StorageManager {

    static JFrame frame;


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> { //Makes it so Swing components are created, modified, and queried only from the event-dispatching thread to avoid deadlock

            frame = new JFrame();

            frame.setTitle("Storage Manager"); //Title of the frame
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //It terminates the program when closing app
            frame.setSize(850, 650);
            frame.setResizable(false); //Stops the frame from being resized
            frame.setLocationRelativeTo(null); //Sets the frame to the centre of the screen

            ImageIcon image = new ImageIcon("hard-drive.png"); //Creates an ImageIcon
            frame.setIconImage(image.getImage()); //Changes default java icon to ImageIcon
            frame.setVisible(true); //Makes the frame visible

            JPanel mainPanel = new JPanel(new BorderLayout()); //Adds a border to
            mainPanel.setBackground(new Color(24, 34, 51)); //Sets the colour of mainPanel

            JPanel header = new JPanel();
            header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
            header.setBorder(new EmptyBorder(15, 15, 10, 15));

            JButton refreshButton = new JButton("Refresh");
            refreshButton.setFont(new Font("serif", Font.PLAIN, 16));
            refreshButton.setBackground(new Color(50, 125, 192));
            refreshButton.setForeground(Color.WHITE);

            JPanel footer = new JPanel();
            footer.setBackground(new Color(24, 34, 51));
            footer.setBorder(new EmptyBorder(15, 15, 10, 15));
            footer.add(refreshButton);

            mainPanel.add(header, BorderLayout.NORTH);
            mainPanel.add(footer, BorderLayout.SOUTH);


            frame.add(mainPanel);
        });
    }



}
