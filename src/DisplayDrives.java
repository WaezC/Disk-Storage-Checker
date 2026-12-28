import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.io.File;

public class DisplayDrives {

    static void displayDrives() {

        FileSystemView fsv = FileSystemView.getFileSystemView(); //Returns the type of drive

        File[] drives = File.listRoots();
        if(drives.length > 0 && drives != null) {
          for (File drive : drives) {
              long totalSpace = drive.getTotalSpace(); //Returns the total size of drive in bytes
              long freeSpace = drive.getFreeSpace(); //Returns the free space of the drive in bytes
              long usedSpace = totalSpace - freeSpace;

              JPanel drivePanel = new JPanel();
              drivePanel.setLayout(new BoxLayout(drivePanel, BoxLayout.Y_AXIS));
              drivePanel.setBackground(new Color(42, 65, 72));
              drivePanel.setBorder(new EmptyBorder(18, 20, 18, 20));
              drivePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

              JProgressBar progressBar = new JProgressBar(0, 100);  //Adds a progress bar to show how much storage is used
              progressBar.setForeground(new Color(55, 145, 220));
              progressBar.setBackground(new Color(65, 78, 98));
              progressBar.setPreferredSize(new Dimension(700, 22)); //Sets the dimensions of progress bar

              JLabel driveName = new JLabel("Drive Name: " + drive);
              JLabel driveType = new JLabel("Type Of Drive : "+fsv.getSystemTypeDescription(drive));
              JLabel driveTotal = new JLabel("Total: " + totalSpace/(1024*1024*1024) + " GB"); //Returns storage space in GB
              JLabel driveFree = new JLabel("Free: " + freeSpace/(1024*1024*1024) + " GB");
              JLabel driveUsed = new JLabel("Used: " + usedSpace/(1024*1024*1024) + " GB");

              drivePanel.add(driveName);
              drivePanel.add(driveType);
              drivePanel.add(driveTotal);
              drivePanel.add(driveFree);
              drivePanel.add(driveUsed);
              drivePanel.add(progressBar);

          }
        }

    }
}
