package view;
import control.Menu_controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static control.Menu_controller.setting_button_clicked;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(2, 1));

        JButton newGameButton = new JButton("New Game");
        // No action listener - you can add your own later
        newGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Menu_controller.newGameButton_button_clicked();
            }
        });


        JButton settingsButton = new JButton("Settings");
        // No action listener - you can add your own later, e.g., to call openSettings()
        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Menu_controller.setting_button_clicked();
            }
        });

        mainPanel.add(newGameButton);
        mainPanel.add(settingsButton);

        add(mainPanel);
        //now main panel is the mainmenu JFrame
    }

    public void openSettings() {
        JDialog settingsDialog = new JDialog(this, "Settings", true);
        settingsDialog.setSize(400, 200);
        settingsDialog.setLocationRelativeTo(this);

        JPanel settingsPanel = new JPanel();
        settingsPanel.setLayout(new GridLayout(3, 1));

        // First switch: e.g., Theme (Light/Dark)
        JPanel themeSwitch = createSwitchPanel("Theme", new String[]{"Light", "Dark"});
        settingsPanel.add(themeSwitch);

        // Second switch: e.g., Difficulty (Easy/Medium/Hard)
        JPanel difficultySwitch = createSwitchPanel("Difficulty", new String[]{"Easy", "Medium", "Hard"});
        settingsPanel.add(difficultySwitch);

        // Active button: e.g., Sound (checkbox)
        JPanel soundActive = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel soundLabel = new JLabel("rotation");
        JCheckBox soundCheckBox = new JCheckBox();
        soundCheckBox.setSelected(true); // Default on
        // No additional listener needed for checkbox - it toggles itself
        soundActive.add(soundLabel);
        soundActive.add(soundCheckBox);
        settingsPanel.add(soundActive);

        settingsDialog.add(settingsPanel);
        settingsDialog.setVisible(true);
    }

    private JPanel createSwitchPanel(String labelText, String[] options) {
        JPanel switchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel label = new JLabel(labelText);
        JButton leftButton = new JButton("<");
        JLabel valueLabel = new JLabel(options[0]);
        JButton rightButton = new JButton(">");

        final int[] index = {0}; // To track current option index

        leftButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                index[0] = (index[0] - 1 + options.length) % options.length;
                valueLabel.setText(options[index[0]]);
            }
        });

        rightButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                index[0] = (index[0] + 1) % options.length;
                valueLabel.setText(options[index[0]]);
            }
        });

        switchPanel.add(label);
        switchPanel.add(leftButton);
        switchPanel.add(valueLabel);
        switchPanel.add(rightButton);

        return switchPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}