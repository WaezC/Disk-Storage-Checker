import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.*;


public class StorageManager {

    static JFrame frame;


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            frame = new JFrame();

            frame.setTitle("Storage Manager");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //It terminates the program when closing app
            frame.setSize(850, 650);
            frame.setResizable(false); //Stops the frame from being resized
            frame.setLocationRelativeTo(null); //Sets the frame to the centre of the screen

            ImageIcon image = new ImageIcon("hard-drive.png");
            frame.setIconImage(image.getImage());
            frame.setVisible(true);
        });
    }



}
