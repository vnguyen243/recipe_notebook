package ui;

import javax.swing.*;


// OpeningScreen represents a splash screen displayed at the start of the application.
// It shows an image for a few seconds before transitioning to the main application.
public class OpeningScreen {
    
    private JFrame openingFrame;

    // MODIFIES: this
    // EFFECTS: Creates an undecorated JFrame, loads an image, 
    //          and shows it for 3 seconds before closing.
    public OpeningScreen() {
        openingFrame = new JFrame();
        openingFrame.setUndecorated(true);
        openingFrame.setSize(600, 400);
        openingFrame.setLocationRelativeTo(null);

        ImageIcon openingIcon = new ImageIcon("data/image/welcome.jpg");
        JLabel openingLabel = new JLabel(openingIcon);
        openingFrame.add(openingLabel);

        openingFrame.setVisible(true);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        openingFrame.dispose();
    }
}
