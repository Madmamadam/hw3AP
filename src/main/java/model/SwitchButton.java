package model;

import control.MainMenu_controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwitchButton extends javax.swing.JFrame {
    private JPanel panel;
    private JButton leftButton ;
    private JLabel  valueLabel;
    private JButton rightButton ;
    private String[] options;
    private int optionIndex;
    public void SwitchButton(String[] optionarr) {
        this.options=optionarr;
        panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton leftButton = new JButton("<");
        JLabel valueLabel = new JLabel(options[0]);
        JButton rightButton = new JButton(">");
        int optionIndex = 0;
        panel.add(leftButton);
        panel.add(valueLabel);
        panel.add(rightButton);
        buttonlisetner(this);
    }

    public JPanel getPanel() {
        return panel;
    }

    private void buttonlisetner(SwitchButton switchButton) {
        leftButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainMenu_controller.switchButtonClicked(switchButton,false);
            }
        });
        rightButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainMenu_controller.switchButtonClicked(switchButton,true);
            }
        });

    }

    public int getOptionIndex() {
        return optionIndex;
    }
    private void setOptionIndex(int optionIndex) {
        this.optionIndex = optionIndex;
        this.valueLabel.setText(options[optionIndex]);

    }
    public void safeSetOptionIndex(int optionIndex) {
        if(optionIndex>=options.length){
            optionIndex=options.length-1;
        }
        if(optionIndex<0){
            optionIndex=0;
        }
        setOptionIndex(optionIndex);
    }

}
