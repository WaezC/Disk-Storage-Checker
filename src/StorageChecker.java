import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.*;


public class StorageChecker {

    static JFrame frame; //Creates the main window
    static JPanel driveList; //Creates panel to hold list of drives

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> { //Makes it so Swing components are created, modified, and queried only from the event-dispatching thread to avoid deadlock

            frame = new JFrame();

            frame.setTitle("Storage Checker"); //Title of the frame
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //It terminates the program when closing app
            frame.setSize(850, 650);
            frame.setResizable(false); //Stops the frame from being resized
            frame.setLocationRelativeTo(null); //Sets the frame to the centre of the screen

            ImageIcon image = new ImageIcon("hard-drive.png"); //Creates an ImageIcon
            frame.setIconImage(image.getImage()); //Changes default java icon to ImageIcon
            frame.setVisible(true); //Makes the frame visible

            JPanel mainPanel = new JPanel(new BorderLayout()); //Creates the main panel
            mainPanel.setBackground(new Color(17, 24, 39)); //Sets the colour of mainPanel

            driveList = new JPanel(); //Creates panel to hold drives
            driveList.setLayout(new BoxLayout(driveList, BoxLayout.Y_AXIS)); //Makes it so the drives are in a list
            driveList.setBackground(new Color(17, 24, 39));
            driveList.setBorder(new EmptyBorder(10, 25, 10, 25));

            JButton refreshButton = new JButton("Refresh"); //Adds a button to refresh the drives
            refreshButton.setFont(new Font("serif", Font.PLAIN, 16));
            refreshButton.setFocusPainted(false); //Removes the outline of the text inside the button
            refreshButton.setBackground(new Color(37, 99, 235));
            refreshButton.setForeground(Color.WHITE); //Makes the button text white
            refreshButton.addActionListener(e -> DisplayDrives.displayDrives()); //Refreshes the drive list when refresh button is clicked

            //Separates the main panel into three different sections
            JPanel header = new JPanel(); //Creates the header section
            header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
            header.setOpaque(false);
            header.setBorder(new EmptyBorder(15, 15, 10, 15));

            JScrollPane centre = new JScrollPane(driveList); //Allows to scroll if there are multiple drives
            centre.setBorder(null);
            centre.getViewport().setBackground(new Color(17, 24, 39));

            JPanel footer = new JPanel(); //Creates the footer section
            footer.setBackground(new Color(17, 24, 39));
            footer.setBorder(new EmptyBorder(15, 15, 5, 15));
            footer.add(refreshButton); //Adds refresh button to footer

            JLabel title = new JLabel("Storage Checker");
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Montserrat", Font.BOLD, 22));

            header.add(title); //Adds title to header
            header.add(Box.createRigidArea(new Dimension(0, 5))); //Makes a gap below the title

            //Puts the header at the top, drive list in the centre and footer at the bottom
            mainPanel.add(header, BorderLayout.NORTH);
            mainPanel.add(centre, BorderLayout.CENTER);
            mainPanel.add(footer, BorderLayout.SOUTH);


            frame.add(mainPanel); //Adds the main panel to frame
            DisplayDrives.displayDrives(); //Shows the drives
        });
    }
}
