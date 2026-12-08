package org.cis1200.descend;

// imports necessary libraries for Java swing

import javax.swing.*;
import java.awt.*;

/**
 * Game Main class that specifies the frame and widgets of the GUI
 */
public class RunDescend implements Runnable {
    public void run() {
        // NOTE: Recall that the 'final' keyword notes immutability even for
        // local variables.

        // Top-level frame in which game components live.
        // Be sure to change "TOP LEVEL FRAME" to the name of your game
        final JFrame frame = new JFrame("DESCEND");
        frame.setLocation(300, 300);

        // Status panel
        final JPanel status_panel = new JPanel();
        frame.add(status_panel, BorderLayout.SOUTH);
        final JLabel status = new JLabel("Running...");
        status_panel.add(status);

        // Main playing area
        final DescendCourt court = new DescendCourt(status);
        frame.add(court, BorderLayout.CENTER);

        // Reset button
        final JPanel control_panel = new JPanel();
        frame.add(control_panel, BorderLayout.NORTH);

        // Note here that when we add an action listener to the reset button, we
        // define it as an anonymous inner class that is an instance of
        // ActionListener with its actionPerformed() method overridden. When the
        // button is pressed, actionPerformed() will be called.
        final JButton reset = new JButton("Restart");
        reset.addActionListener(e -> court.reset());
        control_panel.add(reset);

        final JButton load = new JButton("Load");
        load.addActionListener(e -> court.load());
        control_panel.add(load);

        // Put the frame on the screen
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        String instructions = "DESCEND\n" +
                "The goal is to descend 10 floors, " +
                "which become darker and deadlier as you go.\n\n" +
                "CONTROLS:\n" +
                "Arrow Keys: Control your movement.\n" +
                "Space: Attacks nearby enemies.\n\n" +
                "Yellow tiles heal and save. " +
                "Brown tiles are staircases.\n" +
                "'Load' restores your last save, 'Restart' starts over.\n" +
                "Zombies (red) chase you, Sweepers (purple) patrol.\n" +
                "If your HP reaches 0, you lose.";

        // Start game
        court.reset();

        JOptionPane.showMessageDialog(
                frame, instructions, "How to Play", JOptionPane.INFORMATION_MESSAGE
        );

    }
}
