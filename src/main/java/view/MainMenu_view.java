package view;
import control.MainMenu_controller;
import model.Configs;
import model.Pairss;
import model.SwitchButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class MainMenu_view extends JFrame {
    Configs configs = Configs.getInstance();
    public MainMenu_view() {
        setTitle("Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(2, 1));

        JButton newGameButton = new JButton("New Game");
        newGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainMenu_controller.newGameButton_button_clicked();
            }
        });


        JButton settingsButton = new JButton("Settings");
        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainMenu_controller.setting_button_clicked();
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
        // ADD THIS BLOCK TO HANDLE THE CLOSE EVENT
        settingsDialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                MainMenu_controller.setting_closeButton_clicked();
            }
        });

        JPanel settingsPanel = new JPanel();
        settingsPanel.setLayout(new GridLayout(3, 1));

        // First switch
        ArrayList<String> firstButtonOptions = new ArrayList<>();
        for (Pairss pair : configs.getGameDimensionPairs()) {
            firstButtonOptions.add(pair.getName());
        }
        JPanel firstSwitchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel firstLabel = new JLabel("game dimension: ");
        SwitchButton firstswitchbutton = new SwitchButton(firstButtonOptions,"gameDimensionIndex");
        firstSwitchPanel.add(firstLabel);
        firstSwitchPanel.add(firstswitchbutton.getPanel());
        settingsPanel.add(firstSwitchPanel);

        // Second switch: e.g., Difficulty (Easy/Medium/Hard)

        ArrayList<String> secondButtonOptions = new ArrayList<>();
        for (Pairss pair : configs.getResolutionPairs()) {
            secondButtonOptions.add(pair.getName());
        }
        JPanel secondSwitchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel secondLabel = new JLabel("game resolution: ");
        SwitchButton secondswitchbutton = new SwitchButton(secondButtonOptions,"resolutionIndex");
        secondSwitchPanel.add(secondLabel);
        secondSwitchPanel.add(secondswitchbutton.getPanel());
        settingsPanel.add(secondSwitchPanel);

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
        JPanel switchbutton = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel label = new JLabel(labelText);
        JButton leftButton = new JButton("<");
        JLabel valueLabel = new JLabel(options[0]);
        JButton rightButton = new JButton(">");

        final int[] index = {0}; // To track current option index

        switchPanel.add(label);
        switchPanel.add(leftButton);
        switchPanel.add(valueLabel);
        switchPanel.add(rightButton);

        return switchPanel;
    }

}