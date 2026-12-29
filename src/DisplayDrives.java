import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.io.File;

public class DisplayDrives {

    static void displayDrives() {

        StorageChecker.driveList.removeAll(); //Clears the drive panel so it does not duplicate the drives
        StorageChecker.driveList.setBackground(new Color(24, 34, 51));

        FileSystemView fsv = FileSystemView.getFileSystemView(); //Returns the type of drive

        File[] drives = File.listRoots();
        if(drives.length > 0 && drives != null) {
          for (File drive : drives) {
              long totalSpace = drive.getTotalSpace(); //Returns the total size of drive in bytes
              long freeSpace = drive.getFreeSpace(); //Returns the free space of the drive in bytes
              long usedSpace = totalSpace - freeSpace;

              if (totalSpace == 0) { //Skips drives that have no size
                  continue;
              }

              int percentage = (int) ((double) usedSpace / totalSpace * 100);

              JPanel drivePanel = new JPanel();
              drivePanel.setLayout(new BoxLayout(drivePanel, BoxLayout.Y_AXIS));
              drivePanel.setBackground(new Color(31, 41, 55));
              drivePanel.setBorder(new EmptyBorder(18, 20, 18, 20));
              drivePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

              JProgressBar progressBar = new JProgressBar(0, 100);  //Adds a progress bar to show how much storage is used
              progressBar.setValue(percentage); //Fills the bar
              progressBar.setStringPainted(true); //Shows the text in the bar
              progressBar.setString(percentage + "% used");
              progressBar.setForeground(new Color(56, 189, 248));
              progressBar.setBackground(new Color(55, 70, 91));
              progressBar.setBorder(BorderFactory.createLineBorder(new Color(71, 85, 105), 1));
              progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
              progressBar.setPreferredSize(new Dimension(700, 22)); //Sets the dimensions of progress bar

              JLabel driveName = new JLabel("Drive: " + drive);
              JLabel driveType = new JLabel("Type Of Drive : "+fsv.getSystemTypeDescription(drive));
              JLabel driveTotal = new JLabel("Total: " + totalSpace/(1024*1024*1024) + " GB"); //Returns storage space in GB
              JLabel driveFree = new JLabel("Free: " + freeSpace/(1024*1024*1024) + " GB");
              JLabel driveUsed = new JLabel("Used: " + usedSpace/(1024*1024*1024) + " GB");

              Color driveColour = new Color(251, 191, 36);
              Color storageColour = new Color(167, 243, 208);

              driveName.setForeground(driveColour);
              driveType.setForeground((driveColour));
              driveTotal.setForeground(storageColour);
              driveFree.setForeground(storageColour);
              driveUsed.setForeground(storageColour);

              //Adds the labels to the drive panel
              drivePanel.add(driveName);
              drivePanel.add(driveType);
              drivePanel.add(driveTotal);
              drivePanel.add(driveFree);
              drivePanel.add(driveUsed);
              drivePanel.add(Box.createRigidArea(new Dimension(0, 15))); //Adds a gap above progress bar
              drivePanel.add(progressBar);

              StorageChecker.driveList.add(drivePanel);
              StorageChecker.driveList.add(Box.createRigidArea(new Dimension(0, 15)));
          }
        }

        StorageChecker.driveList.revalidate(); //Updates the drives panel after adding or removing drives
        StorageChecker.driveList.repaint(); //Refreshes the drive list
    }
}
